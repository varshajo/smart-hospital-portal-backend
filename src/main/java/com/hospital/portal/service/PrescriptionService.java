package com.hospital.portal.service;

import com.hospital.portal.dto.PrescriptionRequest;
import com.hospital.portal.entity.Appointment;
import com.hospital.portal.entity.Medicine;
import com.hospital.portal.entity.Prescription;
import com.hospital.portal.exception.HospitalException;
import com.hospital.portal.repository.AppointmentRepository;
import com.hospital.portal.repository.MedicineRepository;
import com.hospital.portal.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Transactional
    public Prescription generatePrescriptionAndBill(PrescriptionRequest request) {
        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() -> new HospitalException("Appointment not found!"));

        double totalBill = 0.0;
        List<String> summaryList = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : request.getMedicines().entrySet()) {
            String medName = entry.getKey();
            int qtyNeeded = entry.getValue();

            Medicine med = medicineRepository.findByNameIgnoreCase(medName)
                    .orElseThrow(() -> new HospitalException("Medicine not found in pharmacy: " + medName));

            if (med.getExpiryDate().isBefore(LocalDate.now())) {
                throw new HospitalException("Cannot prescribe expired medicine: " + medName);
            }

            if (med.getStockQuantity() < qtyNeeded) {
                throw new HospitalException("Insufficient stock for " + medName + ". Available: " + med.getStockQuantity());
            }

            med.setStockQuantity(med.getStockQuantity() - qtyNeeded);
            medicineRepository.save(med);

            totalBill += med.getPricePerUnit() * qtyNeeded;
            summaryList.add(med.getName() + " x" + qtyNeeded);
        }

        appointment.setStatus("COMPLETED");
        appointmentRepository.save(appointment);

        Prescription prescription = new Prescription();
        prescription.setAppointment(appointment);
        prescription.setDiagnosis(request.getDiagnosis());
        prescription.setPrescribedMedicines(String.join(", ", summaryList));
        prescription.setLabTestsRecommended(request.getLabTestsRecommended());
        prescription.setLabReportStatus(request.getLabTestsRecommended() != null ? "PENDING" : "NOT_REQUIRED");
        prescription.setTotalMedicineBill(totalBill);
        prescription.setCreatedAt(LocalDateTime.now());

        return prescriptionRepository.save(prescription);
    }

    public Prescription updateLabReportStatus(Long prescriptionId, String status) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new HospitalException("Prescription not found!"));
        prescription.setLabReportStatus(status.toUpperCase());
        return prescriptionRepository.save(prescription);
    }
}

