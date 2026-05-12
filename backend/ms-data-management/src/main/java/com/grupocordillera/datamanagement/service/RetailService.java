package com.grupocordillera.datamanagement.service;

import com.grupocordillera.datamanagement.dto.RetailDTO;
import com.grupocordillera.datamanagement.factory.RetailFactory;
import com.grupocordillera.datamanagement.model.Retail;
import com.grupocordillera.datamanagement.repository.RetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RetailService {

    private final RetailRepository retailRepository;
    private final RetailFactory retailFactory;

    public List<RetailDTO> getAllActiveRetails() {
        List<Retail> activeRetails = retailRepository.findByIsActiveTrue();
        return retailFactory.toDTOList(activeRetails);
    }

    public List<RetailDTO> getRetailsBySector(String sector) {
        List<Retail> retails = retailRepository.findBySector(sector);
        return retailFactory.toDTOList(retails);
    }

    public RetailDTO saveRetail(Retail retail) {
        Retail savedRetail = retailRepository.save(retail);
        return retailFactory.toDTO(savedRetail);
    }

    public RetailDTO getRetailById(Long id) {
        return retailRepository.findById(id)
                .map(retailFactory::toDTO)
                .orElse(null);
    }
}
