public class GatePass {

    private static final long serialVersionUID = 1L;
    private String qrToken;
    private String visitorName;
    private String passType;
    private boolean valid;
    private boolean checkedIn;

    public GatePass(String qrToken, String visitorName, String passType, boolean valid) {
        this.qrToken = qrToken;
        this.visitorName = visitorName;
        this.passType = passType;
        this.valid = valid;
        this.checkedIn = false;
    }

    public String getQrToken() { return qrToken; }
    public String getVisitorName() { return visitorName; }
    public String getPassType() { return passType; }
    public boolean isValid() { return valid; }
    public void setValid(boolean valid) { this.valid = valid; }
    public boolean isCheckedIn() { return checkedIn; }
    public void setCheckedIn(boolean checkedIn) { this.checkedIn = checkedIn; }
}
