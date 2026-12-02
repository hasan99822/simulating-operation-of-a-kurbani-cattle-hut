import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SecurityLogEntry {

    private static final long serialVersionUID = 1L;
    private String logId;
    private String category;
    private String referenceZoneOrBay;
    private String priorityOrStatus;
    private String details;
    private String timestamp;

    public SecurityLogEntry(String logId, String category, String referenceZoneOrBay,
                            String priorityOrStatus, String details) {
        this.logId = logId;
        this.category = category;
        this.referenceZoneOrBay = referenceZoneOrBay;
        this.priorityOrStatus = priorityOrStatus;
        this.details = details;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public String getLogId() { return logId; }
    public String getCategory() { return category; }
    public String getReferenceZoneOrBay() { return referenceZoneOrBay; }
    public String getPriorityOrStatus() { return priorityOrStatus; }
    public String getDetails() { return details; }
    public String getTimestamp() { return timestamp; }
}
