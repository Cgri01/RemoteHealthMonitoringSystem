package models;

import java.util.ArrayList;
import java.util.List;


public class Doctor extends Person {
    private String specialization;
    private List<Patient> assignedPatients;
    private List<Alert> pendingAlerts;
    
    public Doctor(String id, String name, String email, String phoneNumber, String specialization) {
        super(id, name, email, phoneNumber);
        this.specialization = specialization;
        this.assignedPatients = new ArrayList<>();
        this.pendingAlerts = new ArrayList<>();
    }
    
    public void addPatient(Patient patient) {
        assignedPatients.add(patient);
    }
    
    public void addAlert(Alert alert) {
        pendingAlerts.add(alert);
    }
    
    public Recommendation provideRecommendation(Patient patient, String advice) {
        return new Recommendation(this, patient, advice, java.time.LocalDateTime.now());
    }
    
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public List<Patient> getAssignedPatients() { return assignedPatients; }
    public List<Alert> getPendingAlerts() { return pendingAlerts; }
    
    @Override
    public void displayInfo() {
        System.out.println("Doctor ID: " + getId());
        System.out.println("Name: Dr. " + getName());
        System.out.println("Specialization: " + specialization);
        System.out.println("Patients Assigned: " + assignedPatients.size());
    }
}