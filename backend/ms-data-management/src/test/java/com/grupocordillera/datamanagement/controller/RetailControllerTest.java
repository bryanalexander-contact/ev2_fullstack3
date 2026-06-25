package com.grupocordillera.datamanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.grupocordillera.datamanagement.dto.RetailDTO;
import com.grupocordillera.datamanagement.model.Retail;
import com.grupocordillera.datamanagement.service.RetailService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RetailController.class)
public class RetailControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RetailService retailService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should validate GET /api/v1/retail/active returns JSON list of active retails")
    void shouldGetActiveRetails() throws Exception {
        // Arrange
        RetailDTO mockDto = RetailDTO.builder()
                .id(1L)
                .storeName("Store A")
                .city("Santiago")
                .category("Retail")
                .revenue(50000.0)
                .status("ACTIVE")
                .build();
        List<RetailDTO> mockList = List.of(mockDto);

        when(retailService.getAllActiveRetails()).thenReturn(mockList);

        // Act & Assert
        mockMvc.perform(get("/api/v1/retail/active"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].storeName").value("Store A"))
                .andExpect(jsonPath("$[0].city").value("Santiago"))
                .andExpect(jsonPath("$[0].status").value("ACTIVE"));
        
        verify(retailService, times(1)).getAllActiveRetails();
    }

    @Test
    @DisplayName("Should validate GET /api/v1/retail/search?sector=Retail returns matching list")
    void shouldSearchBySector() throws Exception {
        // Arrange
        RetailDTO mockDto = RetailDTO.builder()
                .id(2L)
                .storeName("Store B")
                .category("Retail")
                .build();
        List<RetailDTO> mockList = List.of(mockDto);

        when(retailService.getRetailsBySector("Retail")).thenReturn(mockList);

        // Act & Assert
        mockMvc.perform(get("/api/v1/retail/search").param("sector", "Retail"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(2L))
                .andExpect(jsonPath("$[0].category").value("Retail"));

        verify(retailService, times(1)).getRetailsBySector("Retail");
    }

    @Test
    @DisplayName("Should validate GET /api/v1/retail/{id} returns OK when retail exists")
    void shouldGetByIdFound() throws Exception {
        // Arrange
        RetailDTO mockDto = RetailDTO.builder()
                .id(1L)
                .storeName("Store A")
                .build();

        when(retailService.getRetailById(1L)).thenReturn(mockDto);

        // Act & Assert
        mockMvc.perform(get("/api/v1/retail/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.storeName").value("Store A"));

        verify(retailService, times(1)).getRetailById(1L);
    }

    @Test
    @DisplayName("Should validate GET /api/v1/retail/{id} returns 404 when retail does not exist")
    void shouldGetByIdNotFound() throws Exception {
        // Arrange
        when(retailService.getRetailById(999L)).thenReturn(null);

        // Act & Assert
        mockMvc.perform(get("/api/v1/retail/999"))
                .andExpect(status().isNotFound());

        verify(retailService, times(1)).getRetailById(999L);
    }

    @Test
    @DisplayName("Should validate POST /api/v1/retail creates and returns new retail")
    void shouldCreateRetail() throws Exception {
        // Arrange
        Retail inputRetail = Retail.builder()
                .name("New Store")
                .location("Valparaiso")
                .sector("Retail")
                .annualSales(12000.0)
                .isActive(true)
                .build();

        RetailDTO mockDto = RetailDTO.builder()
                .id(3L)
                .storeName("New Store")
                .city("Valparaiso")
                .category("Retail")
                .revenue(12000.0)
                .status("ACTIVE")
                .build();

        when(retailService.saveRetail(any(Retail.class))).thenReturn(mockDto);

        // Act & Assert
        mockMvc.perform(post("/api/v1/retail")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputRetail)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(3L))
                .andExpect(jsonPath("$.storeName").value("New Store"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        verify(retailService, times(1)).saveRetail(any(Retail.class));
    }
}
