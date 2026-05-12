package com.grupocordillera.bffportal.controller;

import com.grupocordillera.bffportal.dto.DashboardDTO;
import com.grupocordillera.bffportal.service.DashboardService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DashboardController.class)
public class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DashboardService dashboardService;

    @Test
    @DisplayName("Should validate BFF endpoint /api/v1/portal/dashboard returns JSON")
    void shouldValidateBffEndpoint() throws Exception {
        // Arrange
        DashboardDTO mockDto = DashboardDTO.builder()
                .systemStatus("OPERATIONAL")
                .totalSales(1000.0)
                .build();
        
        when(dashboardService.getUnifiedDashboard()).thenReturn(mockDto);

        // Act & Assert
        mockMvc.perform(get("/api/v1/portal/dashboard"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.systemStatus").value("OPERATIONAL"))
                .andExpect(jsonPath("$.totalSales").value(1000.0));
    }
}
