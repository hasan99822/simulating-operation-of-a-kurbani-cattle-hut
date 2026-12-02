import java.time.LocalDateTime;

public class StallHygieneReport {

    private static final long serialVersionUID = 1L;
    private String reportId;
    private String zoneOrStallId;
    private int hygieneScore;
    private String ventilationStatus;
    private String randomCheckResult;
    private LocalDateTime timestamp;

    public StallHygieneReport(String reportId, String zoneOrStallId, int hygieneScore,
                              String ventilationStatus, String randomCheckResult) {
        this.reportId = reportId;
        this.zoneOrStallId = zoneOrStallId;
        this.hygieneScore = hygieneScore;
        this.ventilationStatus = ventilationStatus;
        this.randomCheckResult = randomCheckResult;
        this.timestamp = LocalDateTime.now();
    }

    public String getReportId() { return reportId; }
    public String getZoneOrStallId() { return zoneOrStallId; }
    public int getHygieneScore() { return hygieneScore; }
    public String getVentilationStatus() { return ventilationStatus; }
    public String getRandomCheckResult() { return randomCheckResult; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
