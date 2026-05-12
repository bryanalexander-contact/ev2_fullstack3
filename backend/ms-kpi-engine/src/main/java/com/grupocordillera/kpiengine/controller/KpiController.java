package com.grupocordillera.kpiengine.controller;

import com.grupocordillera.kpiengine.service.KpiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/kpi")
@RequiredArgsConstructor
public class KpiController {

    private final KpiService kpiService;

    @GetMapping("/profitability")
    public ResponseEntity<Map<String, Object>> getProfitability(@RequestParam String sector) {
        Double margin = kpiService.getProfitabilityBySector(sector);
        
        Map<String, Object> response = new HashMap<>();
        response.put("sector", sector);
        response.put("profitMargin", margin);
        response.put("unit", "PERCENTAGE");
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/sales/total")
    public ResponseEntity<Map<String, Object>> getTotalSales() {
        Double totalSales = kpiService.getTotalRealTimeSales();
        
        Map<String, Object> response = new HashMap<>();
        response.put("indicator", "Total Sales");
        response.put("value", totalSales);
        response.put("currency", "USD");
        
        return ResponseEntity.ok(response);
    }
}
