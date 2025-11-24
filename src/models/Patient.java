package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Patient class representing patients with chronic conditions
 * Demonstrates inheritance and encapsulation
 */
public class Patient extends Person {
    private String chronicCondition;
    private List<MedicalRecord> medicalRecords;
    private List<VitalSigns> vitalSignsHistory;
    
    public Patient(String id, String name, String email, String phoneNumber, String chronicCondition) {
        super(id, name, email, phoneNumber);
        this.chronicCondition = chronicCondition;
        this.medicalRecords = new ArrayList<>();
        this.vitalSignsHistory = new ArrayList<>();
    }
    
    public void addMedicalRecord(MedicalRecord record) {
        medicalRecords.add(record);
    }
    
    public void addVitalSigns(VitalSigns vitalSigns) {
        vitalSignsHistory.add(vitalSigns);
    }
    
    // Getters and setters
    public String getChronicCondition() { return chronicCondition; }
    public void setChronicCondition(String chronicCondition) { this.chronicCondition = chronicCondition; }
    
    public List<MedicalRecord> getMedicalRecords() { return medicalRecords; }
    public List<VitalSigns> getVitalSignsHistory() { return vitalSignsHistory; }
    
    @Override
    public void displayInfo() {
        System.out.println("Patient ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Condition: " + chronicCondition);
        System.out.println("Email: " + getEmail());
    }
}