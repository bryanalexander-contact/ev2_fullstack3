package com.grupocordillera.kpiengine.service;

import com.grupocordillera.kpiengine.repository.KpiRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class KpiService {

    private final KpiRepository kpiRepository;

    @Transactional
    public Double getProfitabilityBySector(String sector) {
        log.info("Calculando rentabilidad para el sector: {}", sector);
        try {
            // Simulación de llamada a Procedimiento Almacenado mediante @Procedure
            return kpiRepository.calculateProfitability(sector);
        } catch (Exception e) {
            log.warn("Procedimiento SP_CALC_PROFITABILITY no encontrado o fallo en simulación. Retornando valor mock.");
            return Math.random() * 100; // Simulación de resultado
        }
    }

    @Transactional
    public Double getTotalRealTimeSales() {
        log.info("Calculando ventas totales en tiempo real");
        try {
            return kpiRepository.calculateTotalSales();
        } catch (Exception e) {
            log.warn("Procedimiento SP_CALC_TOTAL_SALES no encontrado. Retornando valor mock.");
            return Math.random() * 500000;
        }
    }
}
