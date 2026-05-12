package com.grupocordillera.bffportal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardDTO {
    private List<Object> stores;
    private Double totalSales;
    private Double averageProfitability;
    private String systemStatus;
    private String lastUpdate;
}
