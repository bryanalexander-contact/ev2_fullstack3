package com.grupocordillera.kpiengine.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQueries;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
        name = "calculateProfitability",
        procedureName = "SP_CALC_PROFITABILITY",
        parameters = {
            @StoredProcedureParameter(mode = ParameterMode.IN, name = "sector_name", type = String.class),
            @StoredProcedureParameter(mode = ParameterMode.OUT, name = "profit_margin", type = Double.class)
        }
    )
})
public class KpiResult {
    @Id
    private String indicatorId;
    private String name;
    private Double value;
}
