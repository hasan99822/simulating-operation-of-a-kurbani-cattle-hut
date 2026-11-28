package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class ExitHealthPermitController {
    @FXML private ComboBox<String> g7CattleCombo;
    @FXML private TextField g7ReceiptField;
    @FXML private TextArea g7PermitArea;

    @FXML
    public void initialize() {
        List<CattleHealthRecord> all = FileManager.loadList(FileManager.CATTLE_HEALTH_FILE);
        g7CattleCombo.setItems(FXCollections.observableArrayList(
                all.stream().filter(r -> "Approved".equalsIgnoreCase(r.getClearanceStatus()))
                        .map(CattleHealthRecord::getCattleId).collect(Collectors.toList())));
    }

    @FXML
    public void handleG7IssuePermit(ActionEvent actionEvent) {
        String cid = g7CattleCombo.getValue();
        String receipt = g7ReceiptField.getText().trim();
        if (cid == null || receipt.isEmpty()) {
            g7PermitArea.setText("Select an Approved Cattle ID and enter the Buyer Receipt ID.");
            return;
        }
        List<CattleHealthRecord> all = FileManager.loadList(FileManager.CATTLE_HEALTH_FILE);
        String earTag = "";
        for (CattleHealthRecord r : all) {
            if (r.getCattleId().equals(cid)) {
                r.setExitPermitIssued(true);
                r.setBuyerReceiptId(receipt);
                earTag = r.getEarTagNumber();
            }
        }
        FileManager.saveList(FileManager.CATTLE_HEALTH_FILE, all);

        List<ExitClearanceSlip> slips = FileManager.loadList(FileManager.EXIT_SLIP_FILE);
        for (ExitClearanceSlip s : slips) {
            if (s.getReceiptId().equalsIgnoreCase(receipt) || s.getCattleEarTag().equalsIgnoreCase(earTag)) {
                s.setVetExitCertified(true);
            }
        }
        FileManager.saveList(FileManager.EXIT_SLIP_FILE, slips);

        g7PermitArea.setText("=== DIGITAL EXIT HEALTH PERMIT ===\n"
                + "Permit No: EXIT-VET-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase() + "\n"
                + "Cattle ID: " + cid + " | Ear Tag: " + earTag + "\n"
                + "Buyer Receipt: " + receipt + "\n"
                + "Status: CERTIFIED FIT FOR TRANSPORT");
    }
}

