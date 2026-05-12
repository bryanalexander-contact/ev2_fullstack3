package com.grupocordillera.datamanagement.factory;

import com.grupocordillera.datamanagement.dto.RetailDTO;
import com.grupocordillera.datamanagement.model.Retail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
}
