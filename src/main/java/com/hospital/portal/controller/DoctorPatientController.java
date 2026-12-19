package com.hospital.portal.controller;

import com.hospital.portal.entity.Doctor;
import com.hospital.portal.entity.Patient;
import com.hospital.portal.service.DoctorPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DoctorPatientController {

    @Autowired
    private DoctorPatientService service;

    @PostMapping("/doctors")
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
        return ResponseEntity.ok(service.addDoctor(doctor));
    }

    @GetMapping("/doctors")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(service.getAllDoctors());
    }

    @GetMapping("/doctors/search")
    public ResponseEntity<List<Doctor>> getBySpecialization(@RequestParam String specialization) {
        return ResponseEntity.ok(service.getDoctorsBySpecialization(specialization));
    }

    @PostMapping("/patients")
    public ResponseEntity<Patient> registerPatient(@RequestBody Patient patient) {
        return ResponseEntity.ok(service.registerPatient(patient));
    }

    @GetMapping("/patients")
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(service.getAllPatients());
    }
}
