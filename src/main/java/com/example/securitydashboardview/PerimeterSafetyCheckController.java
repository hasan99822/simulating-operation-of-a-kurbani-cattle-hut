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

public class PerimeterSafetyCheckController {
    @FXML private TextField g5ZoneField, g5RemarksField;
    @FXML private ComboBox<String> g5ConditionCombo;
    @FXML private TableView<SecurityLogEntry> g5SafetyTable;
    @FXML private TableColumn<SecurityLogEntry, String> g5ColId, g5ColZone, g5ColDetails, g5ColStatus;

    @FXML
    public void initialize() {
        g5ConditionCombo.setItems(FXCollections.observableArrayList("Secure", "Minor Hazard", "Breach / Urgent"));
        g5ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        g5ColZone.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSubjectOrPerson()));
        g5ColDetails.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetails()));
        g5ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        g5SafetyTable.setItems(FXCollections.observableArrayList(readList("security_logs.bin")));
    }

    @FXML
    public void handleG5SubmitSafety(ActionEvent actionEvent) {
        String zone = g5ZoneField.getText().trim();
        String cond = g5ConditionCombo.getValue();
        String remarks = g5RemarksField.getText().trim();
        if (zone.isEmpty() || cond == null) return;

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("SAF-" + (501 + logs.size()), "Perimeter", zone, cond + ": " + remarks, cond));
        writeList("security_logs.bin", logs);

        g5SafetyTable.setItems(FXCollections.observableArrayList(logs));
        g5ZoneField.clear();
        g5RemarksField.clear();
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

