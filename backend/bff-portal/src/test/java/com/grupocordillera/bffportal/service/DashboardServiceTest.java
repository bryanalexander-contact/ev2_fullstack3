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
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
