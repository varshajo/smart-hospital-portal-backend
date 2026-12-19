package com.hospital.portal.repository;

import com.hospital.portal.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    Optional<Medicine> findByNameIgnoreCase(String name);
    
    // Low stock alert (stock < 10)
    List<Medicine> findByStockQuantityLessThan(Integer threshold);
    
    // Expiring soon alert
    List<Medicine> findByExpiryDateBefore(LocalDate date);
}
