package oop.iub.g14pastryshop.nonuser.kitchenHead;
 import java.time.LocalDate;
public class InjuryLogEntry extends KitchenLogActivity{
    private String incidentType;
    private String severity;
    private String medicalAidProvided;

    public InjuryLogEntry(String logId, String staffInCharge, double batchQuantity, LocalDate logDate, String status, String incidentType, String severity, String medicalAidProvided) {
        super(logId, staffInCharge, batchQuantity, logDate, status);
        this.incidentType = incidentType;
        this.severity = severity;
        this.medicalAidProvided = medicalAidProvided;
}
    public String getIncidentType() { return incidentType; }
    public void setIncidentType(String incidentType) { this.incidentType = incidentType; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getMedicalAidProvided() { return medicalAidProvided; }
    public void setMedicalAidProvided(String medicalAidProvided) { this.medicalAidProvided = medicalAidProvided; }

    @Override
    public double calculateOperationalCost() {
        return 500.0;
    }

    @Override
    public String generateSafetyAuditSummary() {
        return "Injury Logged: " + incidentType + " | Severity: " + severity;
    }
    @Override
    public boolean isHazardFree() {
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + " | Incident: " + incidentType + " (" + severity + ")";
    }
}
