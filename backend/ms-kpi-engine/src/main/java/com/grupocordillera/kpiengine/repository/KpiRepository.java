package com.grupocordillera.kpiengine.repository;

import com.grupocordillera.kpiengine.model.KpiResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface KpiRepository extends JpaRepository<KpiResult, String> {

    @Procedure(name = "calculateProfitability")
    Double calculateProfitability(@Param("sector_name") String sectorName);
    
    // Altro esempio di chiamata a procedimiento almacenado
    @Procedure(procedureName = "SP_CALC_TOTAL_SALES")
    Double calculateTotalSales();
}
