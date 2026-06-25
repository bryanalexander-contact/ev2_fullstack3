package com.grupocordillera.kpiengine.service;

import com.grupocordillera.kpiengine.repository.KpiRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class KpiServiceTest {

    @Mock
    private KpiRepository kpiRepository;

    @InjectMocks
    private KpiService kpiService;

    @Test
    @DisplayName("Should simulate Stored Procedure execution for profitability calculation")
    void shouldSimulateStoredProcedureExecution() {
        // Arrange
        String sector = "Retail";
        Double mockMargin = 15.5;
        
        // Mocking the @Procedure call
        when(kpiRepository.calculateProfitability(sector)).thenReturn(mockMargin);

        // Act
        Double result = kpiService.getProfitabilityBySector(sector);

        // Assert
        assertNotNull(result);
        assertEquals(mockMargin, result);
        verify(kpiRepository, times(1)).calculateProfitability(sector);
    }

    @Test
    @DisplayName("Should return random profitability fallback value when procedure fails")
    void shouldReturnProfitabilityFallbackWhenProcedureFails() {
        // Arrange
        String sector = "Retail";
        when(kpiRepository.calculateProfitability(sector)).thenThrow(new RuntimeException("Procedure not found"));

        // Act
        Double result = kpiService.getProfitabilityBySector(sector);

        // Assert
        assertNotNull(result);
        assertTrue(result >= 0.0 && result <= 100.0);
        verify(kpiRepository, times(1)).calculateProfitability(sector);
    }

    @Test
    @DisplayName("Should simulate Stored Procedure execution for total sales calculation")
    void shouldSimulateTotalSalesProcedureExecution() {
        // Arrange
        Double mockTotalSales = 125000.0;
        when(kpiRepository.calculateTotalSales()).thenReturn(mockTotalSales);

        // Act
        Double result = kpiService.getTotalRealTimeSales();

        // Assert
        assertNotNull(result);
        assertEquals(mockTotalSales, result);
        verify(kpiRepository, times(1)).calculateTotalSales();
    }

    @Test
    @DisplayName("Should return random total sales fallback value when procedure fails")
    void shouldReturnTotalSalesFallbackWhenProcedureFails() {
        // Arrange
        when(kpiRepository.calculateTotalSales()).thenThrow(new RuntimeException("Procedure not found"));

        // Act
        Double result = kpiService.getTotalRealTimeSales();

        // Assert
        assertNotNull(result);
        assertTrue(result >= 0.0 && result <= 500000.0);
        verify(kpiRepository, times(1)).calculateTotalSales();
    }
}
