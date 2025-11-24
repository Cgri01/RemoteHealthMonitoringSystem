package models;

import java.time.LocalDateTime;


public class Alert {
    private String id;
    private String patientId;
    private String doctorId;
    private String message;
    private LocalDateTime alertTime;
    private boolean isResolved;
    
    public Alert(String id, String patientId, String doctorId, String message) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.message = message;
        this.alertTime = LocalDateTime.now();
        this.isResolved = false;
    }
    
    public void resolveAlert() {
        this.isResolved = true;
    }
    
    
    public String getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getMessage() { return message; }
    public LocalDateTime getAlertTime() { return alertTime; }
    public boolean isResolved() { return isResolved; }
    
    @Override
    public String toString() {
        return String.format("ALERT: %s [Patient: %s, Time: %s]", 
                           message, patientId, alertTime.toString());
    }
}