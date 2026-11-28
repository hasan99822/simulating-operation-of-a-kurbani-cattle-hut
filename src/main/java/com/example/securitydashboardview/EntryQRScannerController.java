package com.example.securitydashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EntryQRScannerController {
    @FXML private TextField g1PassIdField;
    @FXML private Label g1ScanStatusLabel;
    @FXML private TableView<GatePass> g1PassTable;
    @FXML private TableColumn<GatePass, String> g1ColPassId, g1ColHolder, g1ColType, g1ColStatus;

    @FXML
    public void initialize() {
        if (g1ColPassId != null) {
            g1ColPassId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPassId()));
            g1ColHolder.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getHolderName()));
            g1ColType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPassType()));
            g1ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().isUsed() ? "Used" : "Active"));
        }
        if (g1PassTable != null) {
            g1PassTable.setItems(FXCollections.observableArrayList(readList("gate_passes.bin")));
        }
    }

    @FXML
    public void handleG1ScanPass(ActionEvent actionEvent) {
        String passId = g1PassIdField.getText().trim();
        if (passId.isEmpty()) {
            g1ScanStatusLabel.setText("Enter or scan a Gate Pass ID.");
            return;
        }

        List<GatePass> passes = readList("gate_passes.bin");
        GatePass matched = passes.stream()
                .filter(p -> p.getPassId().equalsIgnoreCase(passId))
                .findFirst().orElse(null);

        if (matched == null) {
            g1ScanStatusLabel.setText("INVALID PASS: " + passId + " not found.");
            return;
        }
        if (matched.isUsed()) {
            g1ScanStatusLabel.setText("DENIED: Pass " + passId + " has already been used.");
            return;
        }

        matched.setUsed(true);
        writeList("gate_passes.bin", passes);

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("ENT-" + (901 + logs.size()), "EntryGate",
                matched.getHolderName(), "Pass: " + passId + " (" + matched.getPassType() + ")", "Granted"));
        writeList("security_logs.bin", logs);

        if (g1PassTable != null) g1PassTable.setItems(FXCollections.observableArrayList(passes));
        g1ScanStatusLabel.setText("ACCESS GRANTED: " + matched.getHolderName() + " (" + matched.getPassType() + ")");
        g1PassIdField.clear();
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

