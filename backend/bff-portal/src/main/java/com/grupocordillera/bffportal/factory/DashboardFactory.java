package com.grupocordillera.bffportal.factory;

import com.grupocordillera.bffportal.dto.DashboardDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Component
public class DashboardFactory {

    /**
     * Patrón Factory Method: Centraliza la creación y transformación
     * de la respuesta consolidada para el cliente frontend.
     */
    public DashboardDTO createDashboard(List<Object> stores, Double totalSales, Double profitability) {
        return DashboardDTO.builder()
                .stores(stores)
                .totalSales(totalSales != null ? totalSales : 0.0)
                .averageProfitability(profitability != null ? profitability : 0.0)
                .systemStatus("OPERATIONAL")
                .lastUpdate(LocalDateTime.now().toString())
                .build();
    }

    public DashboardDTO createFallbackDashboard(String reason) {
        return DashboardDTO.builder()
                .systemStatus("DEGRADED")
                .lastUpdate(LocalDateTime.now().toString())
                .stores(List.of())
                .totalSales(0.0)
                .averageProfitability(0.0)
                .build();
    }
}
