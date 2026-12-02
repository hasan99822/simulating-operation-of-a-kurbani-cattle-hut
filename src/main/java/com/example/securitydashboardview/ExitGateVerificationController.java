package com.example.securitydashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ExitGateVerificationController {
    @FXML private TextField g2ReceiptField, g2EarTagField;
    @FXML private Label g2StatusLabel;
    @FXML private Button g2OpenBarrierBtn;

    @FXML
    public void initialize() {
        if (g2OpenBarrierBtn != null) g2OpenBarrierBtn.setDisable(true);
    }

    @FXML
    public void handleG2VerifyExitSlip(ActionEvent actionEvent) {
        String receipt = g2ReceiptField.getText().trim();
        String earTag = g2EarTagField.getText().trim();
        if (receipt.isEmpty() || earTag.isEmpty()) {
            g2StatusLabel.setText("Enter both Buyer Receipt ID and Cattle Ear Tag.");
            return;
        }

        List<CattleHealthRecord> records = readList("cattle_health.bin");
        boolean vetCleared = records.stream().anyMatch(r ->
                r.getEarTagNumber().equalsIgnoreCase(earTag)
                        && r.isExitPermitIssued()
                        && receipt.equalsIgnoreCase(r.getBuyerReceiptId()));

        List<ExitClearanceSlip> slips = readList("exit_slips.bin");
        ExitClearanceSlip matched = slips.stream().filter(s ->
                        s.getReceiptId().equalsIgnoreCase(receipt) && s.getCattleEarTag().equalsIgnoreCase(earTag))
                .findFirst().orElse(null);

        if (vetCleared || (matched != null && matched.isPaymentVerified() && matched.isVetExitCertified())) {
            g2StatusLabel.setText("VERIFIED: Payment & Vet Exit Permit valid for " + earTag);
            if (g2OpenBarrierBtn != null) g2OpenBarrierBtn.setDisable(false);
        } else {
            g2StatusLabel.setText("DENIED: Unverified receipt or missing Vet Exit Health Permit.");
            if (g2OpenBarrierBtn != null) g2OpenBarrierBtn.setDisable(true);
        }
    }

    @FXML
    public void handleG2OpenBarrier(ActionEvent actionEvent) {
        String receipt = g2ReceiptField.getText().trim();
        String earTag = g2EarTagField.getText().trim();

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("EXT-" + (801 + logs.size()), "ExitGate",
                earTag, "Receipt: " + receipt + " | Barrier Opened", "Cleared"));
        writeList("security_logs.bin", logs);

        g2StatusLabel.setText("BARRIER OPENED — Exit logged for " + earTag);
        if (g2OpenBarrierBtn != null) g2OpenBarrierBtn.setDisable(true);
        g2ReceiptField.clear();
        g2EarTagField.clear();
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> readList(String path) {
        File f = new File(path);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) { return (List<T>) in.readObject(); }
        catch (Exception e) { return new ArrayList<>(); }
    }

    private <T> void writeList(String path, List<T> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) { out.writeObject(list); }
        catch (IOException e) { e.printStackTrace(); }
    }
}
