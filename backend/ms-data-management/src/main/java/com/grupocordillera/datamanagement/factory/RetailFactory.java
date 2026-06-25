package com.grupocordillera.datamanagement.factory;

import com.grupocordillera.datamanagement.dto.RetailDTO;
import com.grupocordillera.datamanagement.model.Retail;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RetailFactory {

    public RetailDTO toDTO(Retail retail) {
        if (retail == null) return null;

        return RetailDTO.builder()
                .id(retail.getId())
                .storeName(retail.getName())
                .city(retail.getLocation())
                .category(retail.getSector())
                .revenue(retail.getAnnualSales())
                .status(retail.getIsActive() ? "ACTIVE" : "INACTIVE")
                .build();
    }

    public List<RetailDTO> toDTOList(List<Retail> retails) {
        return retails.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
