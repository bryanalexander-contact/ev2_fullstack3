package com.grupocordillera.bffportal.service;

import com.grupocordillera.bffportal.dto.DashboardDTO;
import com.grupocordillera.bffportal.factory.DashboardFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DashboardServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @Spy
    private DashboardFactory dashboardFactory = new DashboardFactory();

    @InjectMocks
    private DashboardService dashboardService;

    @Test
    @DisplayName("Should return consolidated dashboard when all services respond successfully")
    void shouldReturnUnifiedDashboardSuccessfully() {
        // Arrange
        ReflectionTestUtils.setField(dashboardService, "dataManagementUrl", "http://localhost:8081");
        ReflectionTestUtils.setField(dashboardService, "kpiEngineUrl", "http://localhost:8082");

        List<Object> mockStores = List.of("Store A", "Store B");
        Map<String, Object> mockSalesResponse = Map.of("value", 5000.0);
        Map<String, Object> mockKpiResponse = Map.of("profitMargin", 12.5);

        when(restTemplate.getForObject("http://localhost:8081/api/v1/retail/active", List.class))
                .thenReturn(mockStores);
        when(restTemplate.getForObject("http://localhost:8082/api/v1/kpi/sales/total", Map.class))
                .thenReturn(mockSalesResponse);
        when(restTemplate.getForObject("http://localhost:8082/api/v1/kpi/profitability?sector=Retail", Map.class))
                .thenReturn(mockKpiResponse);

        // Act
        DashboardDTO result = dashboardService.getUnifiedDashboard();

        // Assert
        assertNotNull(result);
        assertEquals("OPERATIONAL", result.getSystemStatus());
        assertEquals(mockStores, result.getStores());
        assertEquals(5000.0, result.getTotalSales());
        assertEquals(12.5, result.getAverageProfitability());

        verify(restTemplate, times(1)).getForObject("http://localhost:8081/api/v1/retail/active", List.class);
        verify(restTemplate, times(1)).getForObject("http://localhost:8082/api/v1/kpi/sales/total", Map.class);
        verify(restTemplate, times(1)).getForObject("http://localhost:8082/api/v1/kpi/profitability?sector=Retail", Map.class);
        verify(dashboardFactory, times(1)).createDashboard(mockStores, 5000.0, 12.5);
    }

    @Test
    @DisplayName("Should return fallback response when external KPI service fails (Circuit Breaker logic)")
    void shouldReturnFallbackWhenKpiServiceFails() {
        // Arrange
        Throwable exception = new RuntimeException("Service Down");

        // Act
        DashboardDTO fallbackResponse = dashboardService.getDashboardFallback(exception);

        // Assert
        assertEquals("DEGRADED", fallbackResponse.getSystemStatus());
        assertEquals(0.0, fallbackResponse.getTotalSales());
        verify(dashboardFactory, times(1)).createFallbackDashboard(anyString());
    }
}
