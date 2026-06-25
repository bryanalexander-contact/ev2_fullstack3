package com.grupocordillera.datamanagement.repository;

import com.grupocordillera.datamanagement.model.Retail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RetailRepository extends JpaRepository<Retail, Long> {
    
    List<Retail> findBySector(String sector);
    
    List<Retail> findByIsActiveTrue();
}
