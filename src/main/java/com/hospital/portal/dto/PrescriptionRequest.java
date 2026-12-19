package com.hospital.portal.dto;

import java.util.Map;

public class PrescriptionRequest {
    private Long appointmentId;
    private String diagnosis;
    private String labTestsRecommended;
    private Map<String, Integer> medicines;

    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getLabTestsRecommended() { return labTestsRecommended; }
    public void setLabTestsRecommended(String labTestsRecommended) { this.labTestsRecommended = labTestsRecommended; }

    public Map<String, Integer> getMedicines() { return medicines; }
    public void setMedicines(Map<String, Integer> medicines) { this.medicines = medicines; }
}
