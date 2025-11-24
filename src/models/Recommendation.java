package models;

import java.time.LocalDateTime;


public class Recommendation {
    private String id;
    private Doctor doctor;
    private Patient patient;
    private String advice;
    private LocalDateTime recommendationDate;
    
    public Recommendation(Doctor doctor, Patient patient, String advice, LocalDateTime date) {
        this.id = "REC_" + System.currentTimeMillis();
        this.doctor = doctor;
        this.patient = patient;
        this.advice = advice;
        this.recommendationDate = date;
    }

    public String getId() { return id; }
    public Doctor getDoctor() { return doctor; }
    public Patient getPatient() { return patient; }
    public String getAdvice() { return advice; }
    public LocalDateTime getRecommendationDate() { return recommendationDate; }
    
    @Override
    public String toString() {
        return String.format("Recommendation from Dr. %s: %s", 
                           doctor.getName(), advice);
    }
}