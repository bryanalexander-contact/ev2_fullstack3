package com.grupocordillera.datamanagement.controller;

import com.grupocordillera.datamanagement.dto.RetailDTO;
import com.grupocordillera.datamanagement.model.Retail;
import com.grupocordillera.datamanagement.service.RetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/retail")
@RequiredArgsConstructor
public class RetailController {

    private final RetailService retailService;

    @GetMapping("/active")
    public ResponseEntity<List<RetailDTO>> getActiveRetails() {
        return ResponseEntity.ok(retailService.getAllActiveRetails());
    }

    @GetMapping("/search")
    public ResponseEntity<List<RetailDTO>> searchBySector(@RequestParam String sector) {
        return ResponseEntity.ok(retailService.getRetailsBySector(sector));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RetailDTO> getById(@PathVariable Long id) {
        RetailDTO dto = retailService.getRetailById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<RetailDTO> createRetail(@RequestBody Retail retail) {
        return ResponseEntity.ok(retailService.saveRetail(retail));
    }
}
