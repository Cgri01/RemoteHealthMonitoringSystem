package services;

import models.VitalSigns;
import models.Alert;
import models.Patient;
import models.Doctor;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class MonitoringService {
    private List<Alert> activeAlerts;
    
    public MonitoringService() {
        this.activeAlerts = new ArrayList<>();
    }
    
    public Alert checkVitalSigns(VitalSigns vitalSigns, Patient patient, Doctor doctor) {
        if (vitalSigns.isAbnormal()) {
            String message = String.format("Abnormal vital signs detected for patient %s: %s", 
                                         patient.getName(), vitalSigns.toString());
            Alert alert = new Alert(
                "ALERT_" + System.currentTimeMillis(),
                patient.getId(),
                doctor.getId(),
                message
            );
            activeAlerts.add(alert);
            doctor.addAlert(alert);
            return alert;
        }
        return null;
    }
    
    public List<Alert> getActiveAlerts() {
        return new ArrayList<>(activeAlerts);
    }
    
    public List<Alert> filterUnresolvedAlerts(List<Alert> alerts) {
        return alerts.stream()
                    .filter(alert -> !alert.isResolved())
                    .collect(Collectors.toList());
    }
    
    public void resolveAlert(String alertId) {
        for (Alert alert : activeAlerts) {
            if (alert.getId().equals(alertId)) {
                alert.resolveAlert();
                break;
            }
        }
    }
}