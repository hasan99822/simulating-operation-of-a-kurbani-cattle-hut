import java.time.LocalDateTime;

public class DailyHealthAudit {

    private static final long serialVersionUID = 1L;
    private String treatmentId;
    private String cattleId;
    private String penId;
    private String medicationName;
    private String dosage;
    private String recoveryStatus;
    private LocalDateTime administeredAt;

    public void QuarantineTreatment(String treatmentId, String cattleId, String penId,
                                    String medicationName, String dosage, String recoveryStatus) {
        this.treatmentId = treatmentId;
        this.cattleId = cattleId;
        this.penId = penId;
        this.medicationName = medicationName;
        this.dosage = dosage;
        this.recoveryStatus = recoveryStatus;
        this.administeredAt = LocalDateTime.now();
    }

    public String getTreatmentId() { return treatmentId; }
    public String getCattleId() { return cattleId; }
    public String getPenId() { return penId; }
    public String getMedicationName() { return medicationName; }
    public String getDosage() { return dosage; }
    public String getRecoveryStatus() { return recoveryStatus; }
    public LocalDateTime getAdministeredAt() { return administeredAt; }
}
