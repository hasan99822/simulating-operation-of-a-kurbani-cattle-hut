public class VeterinaryHealthOfficer {

    private static final long serialVersionUID = 1L;
    private String bvcLicenseNumber;
    private String assignedZone;

    public VeterinaryHealthOfficer(String userId, String name, String password, String contactNumber,
                                   String bvcLicenseNumber, String assignedZone) {
        super();
        this.bvcLicenseNumber = bvcLicenseNumber;
        this.assignedZone = assignedZone;
    }

    public String getBvcLicenseNumber() {
        return bvcLicenseNumber;
    }

    public void setBvcLicenseNumber(String bvcLicenseNumber) {
        this.bvcLicenseNumber = bvcLicenseNumber;
    }

    public String getAssignedZone() {
        return assignedZone;
    }

    public void setAssignedZone(String assignedZone) {
        this.assignedZone = assignedZone;
    }


    public String getDashboardFxml() {
        return "/com/example/simulating_operation_of_a_kurbani_cattle_hut/view/VetDashboardView.fxml";

    }
}
