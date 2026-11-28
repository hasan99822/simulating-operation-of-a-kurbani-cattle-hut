public class GateSecurityStaff {

    private static final long serialVersionUID = 1L;
    private String badgeId;
    private String assignedGate;
    private String currentShift;

    public GateSecurityStaff(String userId, String name, String password, String contactNumber,
                             String badgeId, String assignedGate, String currentShift) {
        super();
        this.badgeId = badgeId;
        this.assignedGate = assignedGate;
        this.currentShift = currentShift;
    }

    public String getBadgeId() { return badgeId; }
    public void setBadgeId(String badgeId) { this.badgeId = badgeId; }

    public String getAssignedGate() { return assignedGate; }
    public void setAssignedGate(String assignedGate) { this.assignedGate = assignedGate; }

    public String getCurrentShift() { return currentShift; }
    public void setCurrentShift(String currentShift) { this.currentShift = currentShift; }


    public String getDashboardFxml() {
        return "/com/example/simulating_operation_of_a_kurbani_cattle_hut/view/SecurityDashboardView.fxml";
    }
}
