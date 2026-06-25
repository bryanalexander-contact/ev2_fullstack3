package com.grupocordillera.datamanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RetailDTO {
    private Long id;
    private String storeName;
    private String city;
    private String category;
    private Double revenue;
    private String status;
}
