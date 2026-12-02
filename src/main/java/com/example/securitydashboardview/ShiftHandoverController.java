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

public class ShiftHandoverController {
    @FXML private TextField g7GuardIdField, g7IncomingGuardField, g7NotesField;
    @FXML private ComboBox<String> g7ShiftCombo;
    @FXML private TableView<SecurityLogEntry> g7HandoverTable;
    @FXML private TableColumn<SecurityLogEntry, String> g7ColId, g7ColGuard, g7ColDetails, g7ColStatus;

    @FXML
    public void initialize() {
        g7ShiftCombo.setItems(FXCollections.observableArrayList(
                "Morning (06:00 - 14:00)", "Evening (14:00 - 22:00)", "Night (22:00 - 06:00)"
        ));
        g7ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        g7ColGuard.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSubjectOrPerson()));
        g7ColDetails.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetails()));
        g7ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        g7HandoverTable.setItems(FXCollections.observableArrayList(readList("security_logs.bin")));
    }

    @FXML
    public void handleG7ShiftHandover(ActionEvent actionEvent) {
        String outGuard = g7GuardIdField.getText().trim();
        String inGuard = g7IncomingGuardField.getText().trim();
        String shift = g7ShiftCombo.getValue();
        String notes = g7NotesField.getText().trim();
        if (outGuard.isEmpty() || inGuard.isEmpty() || shift == null) return;

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("SHF-" + (401 + logs.size()), "Handover",
                outGuard + " -> " + inGuard, shift + " | " + notes, "Completed"));
        writeList("security_logs.bin", logs);

        g7HandoverTable.setItems(FXCollections.observableArrayList(logs));
        g7GuardIdField.clear();
        g7IncomingGuardField.clear();
        g7NotesField.clear();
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