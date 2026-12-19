package com.hospital.portal.controller;

import com.hospital.portal.dto.PrescriptionRequest;
import com.hospital.portal.entity.Prescription;
import com.hospital.portal.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping("/generate")
    public ResponseEntity<Prescription> createPrescription(@RequestBody PrescriptionRequest request) {
        return ResponseEntity.ok(prescriptionService.generatePrescriptionAndBill(request));
    }

    @PutMapping("/{id}/lab-status")
    public ResponseEntity<Prescription> updateLabStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(prescriptionService.updateLabReportStatus(id, status));
    }
}
