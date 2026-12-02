public class ExitClearanceSlip {
    private static final long serialVersionUID = 1L;
    private String exitBarcode;
    private String receiptId;
    private String cattleEarTag;
    private String vehiclePlate;
    private boolean paymentVerified;
    private boolean vetExitCertified;
    private boolean gateBarrierOpened;

    public ExitClearanceSlip(String exitBarcode, String receiptId, String cattleEarTag,
                             String vehiclePlate, boolean paymentVerified, boolean vetExitCertified) {
        this.exitBarcode = exitBarcode;
        this.receiptId = receiptId;
        this.cattleEarTag = cattleEarTag;
        this.vehiclePlate = vehiclePlate;
        this.paymentVerified = paymentVerified;
        this.vetExitCertified = vetExitCertified;
        this.gateBarrierOpened = false;
    }

    public String getExitBarcode() { return exitBarcode; }
    public String getReceiptId() { return receiptId; }
    public String getCattleEarTag() { return cattleEarTag; }
    public String getVehiclePlate() { return vehiclePlate; }
    public boolean isPaymentVerified() { return paymentVerified; }
    public void setPaymentVerified(boolean paymentVerified) { this.paymentVerified = paymentVerified; }
    public boolean isVetExitCertified() { return vetExitCertified; }
    public void setVetExitCertified(boolean vetExitCertified) { this.vetExitCertified = vetExitCertified; }
    public boolean isGateBarrierOpened() { return gateBarrierOpened; }
    public void setGateBarrierOpened(boolean gateBarrierOpened) { this.gateBarrierOpened = gateBarrierOpened; }
}
