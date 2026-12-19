package com.hospital.portal.controller;

import com.hospital.portal.entity.Medicine;
import com.hospital.portal.service.PharmacyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pharmacy")
public class PharmacyController {

    @Autowired
    private PharmacyService pharmacyService;

    @PostMapping("/medicines")
    public ResponseEntity<Medicine> addMedicine(@RequestBody Medicine medicine) {
        return ResponseEntity.ok(pharmacyService.addOrUpdateMedicine(medicine));
    }

    @GetMapping("/medicines")
    public ResponseEntity<List<Medicine>> getAllMedicines() {
        return ResponseEntity.ok(pharmacyService.getAllMedicines());
    }

    @GetMapping("/alerts")
    public ResponseEntity<Map<String, List<Medicine>>> getAlerts() {
        return ResponseEntity.ok(pharmacyService.getInventoryAlerts());
    }
}
