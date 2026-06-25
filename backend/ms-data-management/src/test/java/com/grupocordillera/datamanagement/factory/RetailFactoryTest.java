package com.grupocordillera.datamanagement.factory;

import com.grupocordillera.datamanagement.dto.RetailDTO;
import com.grupocordillera.datamanagement.model.Retail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RetailFactoryTest {

    private final RetailFactory retailFactory = new RetailFactory();

    @Test
    @DisplayName("Should transform Retail entity to RetailDTO correctly")
    void shouldTransformEntityToDto() {
        // Arrange
        Retail entity = Retail.builder()
                .id(1L)
                .name("Store A")
                .location("Santiago")
                .sector("Retail")
                .annualSales(50000.0)
                .isActive(true)
                .build();

        // Act
        RetailDTO dto = retailFactory.toDTO(entity);

        // Assert
        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getName(), dto.getStoreName());
        assertEquals(entity.getLocation(), dto.getCity());
        assertEquals("ACTIVE", dto.getStatus());
        assertEquals(50000.0, dto.getRevenue());
    }

    @Test
    @DisplayName("Should transform list of entities to list of DTOs correctly")
    void shouldTransformListToDtoList() {
        // Arrange
        Retail entity1 = Retail.builder().id(1L).isActive(true).build();
        Retail entity2 = Retail.builder().id(2L).isActive(false).build();
        List<Retail> entities = List.of(entity1, entity2);

        // Act
        List<RetailDTO> dtos = retailFactory.toDTOList(entities);

        // Assert
        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals("ACTIVE", dtos.get(0).getStatus());
        assertEquals("INACTIVE", dtos.get(1).getStatus());
    }

    @Test
    @DisplayName("Should return null when transforming null entity")
    void shouldReturnNullWhenEntityIsNull() {
        // Act
        RetailDTO dto = retailFactory.toDTO(null);

        // Assert
        assertNull(dto);
    }
}
