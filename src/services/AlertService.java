package services;

import models.Alert;
import java.util.List;
import java.util.stream.Collectors;


public class AlertService {
    
    public void notifyDoctor(Alert alert) {
        System.out.println("Notifying doctor about: " + alert.getMessage());
        
    
    public List<Alert> filterUnresolvedAlerts(List<Alert> alerts) {
        return alerts.stream()
                    .filter(alert -> !alert.isResolved())
                    .collect(Collectors.toList());
    }
    
    public void displayAlerts(List<Alert> alerts) {
        if (alerts.isEmpty()) {
            System.out.println("No active alerts.");
            return;
        }
        
        System.out.println("\n=== ACTIVE ALERTS ===");
        for (Alert alert : alerts) {
            System.out.println(alert.toString());
        }
    }
}