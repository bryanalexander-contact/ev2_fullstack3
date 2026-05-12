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

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}
