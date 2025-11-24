import models.*;
import services.*;
import java.util.List;  


public class Main {
    public static void main(String[] args) {
        System.out.println("=== Remote Health Monitoring System ===\n");
        
        Doctor drSmith = new Doctor("DOC001", "John Smith", "dr.smith@hospital.com", "123-456-7890", "Cardiology");
        Doctor drJohnson = new Doctor("DOC002", "Sarah Johnson", "dr.johnson@hospital.com", "123-456-7891", "Endocrinology");
        
        Patient patient1 = new Patient("PAT001", "Alice Brown", "alice@email.com", "123-456-7892", "Hypertension");
        Patient patient2 = new Patient("PAT002", "Bob Wilson", "bob@email.com", "123-456-7893", "Diabetes");
        
        drSmith.addPatient(patient1);
        drJohnson.addPatient(patient2);
        
        System.out.println("=== DOCTOR INFORMATION ===");
        drSmith.displayInfo();
        System.out.println();
        drJohnson.displayInfo();
        
        System.out.println("\n=== PATIENT INFORMATION ===");
        patient1.displayInfo();
        System.out.println();
        patient2.displayInfo();
        
        MonitoringService monitoringService = new MonitoringService();
        AlertService alertService = new AlertService();
        
        System.out.println("\n=== VITAL SIGNS MONITORING ===");
        
        VitalSigns normalVitals = new VitalSigns("VS001", "PAT001", 75, 120, 80, 36.8);
        patient1.addVitalSigns(normalVitals);
        System.out.println("Patient 1 - " + normalVitals.toString() + " - NORMAL");
        
        VitalSigns abnormalVitals = new VitalSigns("VS002", "PAT001", 110, 150, 95, 37.5);
        patient1.addVitalSigns(abnormalVitals);
        System.out.println("Patient 1 - " + abnormalVitals.toString() + " - ABNORMAL");
        
        Alert alert = monitoringService.checkVitalSigns(abnormalVitals, patient1, drSmith);
        if (alert != null) {
            alertService.notifyDoctor(alert);
        }
        
        System.out.println("\n=== ALERT MANAGEMENT ===");
        alertService.displayAlerts(monitoringService.getActiveAlerts());
        
        System.out.println("\n=== DOCTOR RECOMMENDATION ===");
        Recommendation recommendation = drSmith.provideRecommendation(
            patient1, 
            "Please reduce salt intake and schedule a follow-up appointment next week."
        );
        System.out.println(recommendation.toString());
        
        System.out.println("\n=== MEDICAL RECORDS ===");
        MedicalRecord record1 = new MedicalRecord("MR001", "PAT001", "Hypertension Stage 1", "Lifestyle modification and medication");
        record1.addMedication("Lisinopril 10mg");
        record1.addMedication("Hydrochlorothiazide 25mg");
        patient1.addMedicalRecord(record1);
        
        System.out.println("Medical Record created: " + record1.toString());
        System.out.println("Medications: " + String.join(", ", record1.getMedications()));
        
        System.out.println("\n=== POLYMORPHISM DEMONSTRATION ===");
        Person[] people = {drSmith, patient1};
        for (Person person : people) {
            person.displayInfo();
            System.out.println("---");
        }
        
        System.out.println("\n=== ALERT RESOLUTION ===");
        monitoringService.resolveAlert(alert.getId());
        System.out.println("Alert resolved: " + alert.getId());
        
        System.out.println("\n=== SYSTEM SUMMARY ===");
        System.out.println("Total Doctors: 2");
        System.out.println("Total Patients: 2");
        
        
        List<Alert> unresolvedAlerts = alertService.filterUnresolvedAlerts(monitoringService.getActiveAlerts());
        System.out.println("Active Alerts: " + unresolvedAlerts.size());
        
        System.out.println("\n=== PROGRAM COMPLETED SUCCESSFULLY ===");
    }
}