package com.grupocordillera.bffportal.service;

import com.grupocordillera.bffportal.dto.DashboardDTO;
import com.grupocordillera.bffportal.factory.DashboardFactory;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardService {

    private final RestTemplate restTemplate;
    private final DashboardFactory dashboardFactory;

    @Value("${services.data-management.url}")
    private String dataManagementUrl;

    @Value("${services.kpi-engine.url}")
    private String kpiEngineUrl;

    /**
     * Patrón Orquestador con Circuit Breaker.
     * Si los microservicios fallan, se activa el fallback para evitar caídas en cascada.
     */
    @CircuitBreaker(name = "dashboardCB", fallbackMethod = "getDashboardFallback")
    public DashboardDTO getUnifiedDashboard() {
        log.info("Orquestando llamada a microservicios...");

        // Llamada a ms-data-management
        List<Object> stores = restTemplate.getForObject(dataManagementUrl + "/api/v1/retail/active", List.class);

        // Llamada a ms-kpi-engine
        Map<String, Object> salesResponse = restTemplate.getForObject(kpiEngineUrl + "/api/v1/kpi/sales/total", Map.class);
        Double totalSales = (Double) salesResponse.get("value");

        Map<String, Object> kpiResponse = restTemplate.getForObject(kpiEngineUrl + "/api/v1/kpi/profitability?sector=Retail", Map.class);
        Double profitability = (Double) kpiResponse.get("profitMargin");

        return dashboardFactory.createDashboard(stores, totalSales, profitability);
    }

    public DashboardDTO getDashboardFallback(Throwable t) {
        log.error("Circuit Breaker activado. Razón: {}", t.getMessage());
        return dashboardFactory.createFallbackDashboard("Service Unavailable: " + t.getMessage());
    }
}
