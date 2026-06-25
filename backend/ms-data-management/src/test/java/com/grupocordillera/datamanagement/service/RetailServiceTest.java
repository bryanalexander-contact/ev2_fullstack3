package com.grupocordillera.datamanagement.service;

import com.grupocordillera.datamanagement.dto.RetailDTO;
import com.grupocordillera.datamanagement.factory.RetailFactory;
import com.grupocordillera.datamanagement.model.Retail;
import com.grupocordillera.datamanagement.repository.RetailRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RetailServiceTest {

    @Mock
    private RetailRepository retailRepository;

    @Mock
    private RetailFactory retailFactory;

    @InjectMocks
    private RetailService retailService;

    @Test
    @DisplayName("Should call repository and return active retails using Repository Pattern")
    void shouldCallRepositoryAndReturnActiveRetails() {
        // Arrange
        Retail retail = new Retail();
        List<Retail> mockList = List.of(retail);
        List<RetailDTO> mockDtoList = List.of(new RetailDTO());
        
        when(retailRepository.findByIsActiveTrue()).thenReturn(mockList);
        when(retailFactory.toDTOList(mockList)).thenReturn(mockDtoList);

        // Act
        List<RetailDTO> result = retailService.getAllActiveRetails();

        // Assert
        assertEquals(1, result.size());
        verify(retailRepository, times(1)).findByIsActiveTrue();
        verify(retailFactory, times(1)).toDTOList(mockList);
    }

    @Test
    @DisplayName("Should return retails filtered by sector")
    void shouldGetRetailsBySector() {
        // Arrange
        Retail retail = new Retail();
        List<Retail> mockList = List.of(retail);
        List<RetailDTO> mockDtoList = List.of(new RetailDTO());

        when(retailRepository.findBySector("Retail")).thenReturn(mockList);
        when(retailFactory.toDTOList(mockList)).thenReturn(mockDtoList);

        // Act
        List<RetailDTO> result = retailService.getRetailsBySector("Retail");

        // Assert
        assertEquals(1, result.size());
        verify(retailRepository, times(1)).findBySector("Retail");
        verify(retailFactory, times(1)).toDTOList(mockList);
    }

    @Test
    @DisplayName("Should save retail and return DTO")
    void shouldSaveRetail() {
        // Arrange
        Retail retail = new Retail();
        Retail savedRetail = new Retail();
        RetailDTO mockDto = new RetailDTO();

        when(retailRepository.save(retail)).thenReturn(savedRetail);
        when(retailFactory.toDTO(savedRetail)).thenReturn(mockDto);

        // Act
        RetailDTO result = retailService.saveRetail(retail);

        // Assert
        assertNotNull(result);
        verify(retailRepository, times(1)).save(retail);
        verify(retailFactory, times(1)).toDTO(savedRetail);
    }

    @Test
    @DisplayName("Should return retail DTO when found by ID")
    void shouldGetRetailByIdFound() {
        // Arrange
        Retail retail = new Retail();
        RetailDTO mockDto = new RetailDTO();

        when(retailRepository.findById(1L)).thenReturn(Optional.of(retail));
        when(retailFactory.toDTO(retail)).thenReturn(mockDto);

        // Act
        RetailDTO result = retailService.getRetailById(1L);

        // Assert
        assertNotNull(result);
        verify(retailRepository, times(1)).findById(1L);
        verify(retailFactory, times(1)).toDTO(retail);
    }

    @Test
    @DisplayName("Should return null when retail not found by ID")
    void shouldGetRetailByIdNotFound() {
        // Arrange
        when(retailRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        RetailDTO result = retailService.getRetailById(999L);

        // Assert
        assertNull(result);
        verify(retailRepository, times(1)).findById(999L);
        verify(retailFactory, never()).toDTO(any());
    }
}
