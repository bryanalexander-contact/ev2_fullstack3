package com.grupocordillera.kpiengine.service;

import com.grupocordillera.kpiengine.repository.KpiRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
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

    private void assertEquals(Double expected, Double actual) {
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }
}
