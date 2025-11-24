package models;

import java.time.LocalDateTime;


public class VitalSigns {
    private String id;
    private String patientId;
    private double heartRate;
    private double systolicBP;
    private double diastolicBP;
    private double temperature;
    private LocalDateTime timestamp;
    
    public VitalSigns(String id, String patientId, double heartRate, double systolicBP, 
                     double diastolicBP, double temperature) {
        this.id = id;
        this.patientId = patientId;
        this.heartRate = heartRate;
        this.systolicBP = systolicBP;
        this.diastolicBP = diastolicBP;
        this.temperature = temperature;
        this.timestamp = LocalDateTime.now();
    }
    
    public boolean isAbnormal() {
        return heartRate < 60 || heartRate > 100 || 
               systolicBP > 140 || diastolicBP > 90 ||
               temperature < 36.0 || temperature > 38.0;
    }
    
    public String getId() { return id; }
    public String getPatientId() { return patientId; }
    public double getHeartRate() { return heartRate; }
    public double getSystolicBP() { return systolicBP; }
    public double getDiastolicBP() { return diastolicBP; }
    public double getTemperature() { return temperature; }
    public LocalDateTime getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        return String.format("Vital Signs [HR: %.0f, BP: %.0f/%.0f, Temp: %.1f°C]", 
                           heartRate, systolicBP, diastolicBP, temperature);
    }
}