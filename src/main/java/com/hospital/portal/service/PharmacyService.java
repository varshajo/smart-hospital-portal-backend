package com.hospital.portal.service;

import com.hospital.portal.entity.Medicine;
import com.hospital.portal.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PharmacyService {

    @Autowired
    private MedicineRepository medicineRepository;

    public Medicine addOrUpdateMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    public Map<String, List<Medicine>> getInventoryAlerts() {
        List<Medicine> lowStock = medicineRepository.findByStockQuantityLessThan(10);
        List<Medicine> expiringSoon = medicineRepository.findByExpiryDateBefore(LocalDate.now().plusDays(30));

        Map<String, List<Medicine>> alerts = new HashMap<>();
        alerts.put("lowStockMedicines", lowStock);
        alerts.put("expiringSoonMedicines", expiringSoon);
        return alerts;
    }
}

