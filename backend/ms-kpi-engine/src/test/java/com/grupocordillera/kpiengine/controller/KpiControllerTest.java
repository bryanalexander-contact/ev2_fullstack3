package com.grupocordillera.kpiengine.controller;

import com.grupocordillera.kpiengine.service.KpiService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(KpiController.class)
public class KpiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KpiService kpiService;

    @Test
    @DisplayName("Should validate GET /api/v1/kpi/profitability returns profitability margin map")
    void shouldGetProfitability() throws Exception {
        // Arrange
        String sector = "Retail";
        Double mockMargin = 15.5;
        when(kpiService.getProfitabilityBySector(sector)).thenReturn(mockMargin);

        // Act & Assert
        mockMvc.perform(get("/api/v1/kpi/profitability").param("sector", sector))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.sector").value(sector))
                .andExpect(jsonPath("$.profitMargin").value(mockMargin))
                .andExpect(jsonPath("$.unit").value("PERCENTAGE"));

        verify(kpiService, times(1)).getProfitabilityBySector(sector);
    }

    @Test
    @DisplayName("Should validate GET /api/v1/kpi/sales/total returns total sales map")
    void shouldGetTotalSales() throws Exception {
        // Arrange
        Double mockTotalSales = 250000.0;
        when(kpiService.getTotalRealTimeSales()).thenReturn(mockTotalSales);

        // Act & Assert
        mockMvc.perform(get("/api/v1/kpi/sales/total"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.indicator").value("Total Sales"))
                .andExpect(jsonPath("$.value").value(mockTotalSales))
                .andExpect(jsonPath("$.currency").value("USD"));

        verify(kpiService, times(1)).getTotalRealTimeSales();
    }
}
