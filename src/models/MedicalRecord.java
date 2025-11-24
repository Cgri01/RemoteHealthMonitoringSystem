package models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class MedicalRecord {
    private String id;
    private String patientId;
    private String diagnosis;
    private String treatment;
    private LocalDateTime recordDate;
    private List<String> medications;
    
    public MedicalRecord(String id, String patientId, String diagnosis, String treatment) {
        this.id = id;
        this.patientId = patientId;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.recordDate = LocalDateTime.now();
        this.medications = new ArrayList<>();
    }
    
    public void addMedication(String medication) {
        medications.add(medication);
    }
    
    
    public String getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getDiagnosis() { return diagnosis; }
    public String getTreatment() { return treatment; }
    public LocalDateTime getRecordDate() { return recordDate; }
    public List<String> getMedications() { return medications; }
    
    @Override
    public String toString() {
        return String.format("Medical Record: %s - %s", diagnosis, treatment);
    }
}