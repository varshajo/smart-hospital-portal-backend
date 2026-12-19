package com.hospital.portal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "appointment_id", nullable = false)
    private Appointment appointment;

    private String diagnosis;

    private String prescribedMedicines;

    private String labTestsRecommended;

    private String labReportStatus;

    private Double totalMedicineBill;

    private LocalDateTime createdAt;

    public Prescription() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getPrescribedMedicines() { return prescribedMedicines; }
    public void setPrescribedMedicines(String prescribedMedicines) { this.prescribedMedicines = prescribedMedicines; }

    public String getLabTestsRecommended() { return labTestsRecommended; }
    public void setLabTestsRecommended(String labTestsRecommended) { this.labTestsRecommended = labTestsRecommended; }

    public String getLabReportStatus() { return labReportStatus; }
    public void setLabReportStatus(String labReportStatus) { this.labReportStatus = labReportStatus; }

    public Double getTotalMedicineBill() { return totalMedicineBill; }
    public void setTotalMedicineBill(Double totalMedicineBill) { this.totalMedicineBill = totalMedicineBill; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}


