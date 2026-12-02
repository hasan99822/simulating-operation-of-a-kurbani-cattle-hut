import java.time.LocalDateTime;

public class CattleHealthRecord {

    private static final long serialVersionUID = 1L;
    private String cattleId;
    private String earTagNumber;
    private String transportBatchId;
    private String breed;
    private double bodyTempF;
    private String physicalObservation;
    private String certificateQrCode;
    private boolean vaccinatedAndDewormed;
    private String clearanceStatus;
    private String clearanceReason;
    private String quarantinePenId;
    private int healthScore;
    private String vitaminDetails;
    private String publicVetNotes;
    private boolean exitPermitIssued;
    private String buyerReceiptId;
    private LocalDateTime lastUpdated;

    public CattleHealthRecord(String cattleId, String earTagNumber, String transportBatchId, String breed,
                              String certificateQrCode, boolean vaccinatedAndDewormed) {
        this.cattleId = cattleId;
        this.earTagNumber = earTagNumber;
        this.transportBatchId = transportBatchId;
        this.breed = breed;
        this.certificateQrCode = certificateQrCode;
        this.vaccinatedAndDewormed = vaccinatedAndDewormed;
        this.clearanceStatus = "Pending";
        this.healthScore = 0;
        this.exitPermitIssued = false;
        this.lastUpdated = LocalDateTime.now();
    }

    public String getCattleId() { return cattleId; }
    public String getEarTagNumber() { return earTagNumber; }
    public String getTransportBatchId() { return transportBatchId; }
    public String getBreed() { return breed; }

    public double getBodyTempF() { return bodyTempF; }
    public void setBodyTempF(double bodyTempF) { this.bodyTempF = bodyTempF; }

    public String getPhysicalObservation() { return physicalObservation; }
    public void setPhysicalObservation(String physicalObservation) { this.physicalObservation = physicalObservation; }

    public String getCertificateQrCode() { return certificateQrCode; }
    public boolean isVaccinatedAndDewormed() { return vaccinatedAndDewormed; }
    public void setVaccinatedAndDewormed(boolean vaccinatedAndDewormed) { this.vaccinatedAndDewormed = vaccinatedAndDewormed; }

    public String getClearanceStatus() { return clearanceStatus; }
    public void setClearanceStatus(String clearanceStatus) { this.clearanceStatus = clearanceStatus; }

    public String getClearanceReason() { return clearanceReason; }
    public void setClearanceReason(String clearanceReason) { this.clearanceReason = clearanceReason; }

    public String getQuarantinePenId() { return quarantinePenId; }
    public void setQuarantinePenId(String quarantinePenId) { this.quarantinePenId = quarantinePenId; }

    public int getHealthScore() { return healthScore; }
    public void setHealthScore(int healthScore) { this.healthScore = healthScore; }

    public String getVitaminDetails() { return vitaminDetails; }
    public void setVitaminDetails(String vitaminDetails) { this.vitaminDetails = vitaminDetails; }

    public String getPublicVetNotes() { return publicVetNotes; }
    public void setPublicVetNotes(String publicVetNotes) { this.publicVetNotes = publicVetNotes; }

    public boolean isExitPermitIssued() { return exitPermitIssued; }
    public void setExitPermitIssued(boolean exitPermitIssued) { this.exitPermitIssued = exitPermitIssued; }

    public String getBuyerReceiptId() { return buyerReceiptId; }
    public void setBuyerReceiptId(String buyerReceiptId) { this.buyerReceiptId = buyerReceiptId; }

    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}
