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

public class CrowdAndZoneControlController {
    @FXML private TextField g3ZoneField, g3HeadcountField;
    @FXML private ComboBox<String> g3DensityCombo;
    @FXML private TableView<SecurityLogEntry> g3CrowdTable;
    @FXML private TableColumn<SecurityLogEntry, String> g3ColId, g3ColZone, g3ColDetails, g3ColStatus;

    @FXML
    public void initialize() {
        g3DensityCombo.setItems(FXCollections.observableArrayList("Normal Flow", "High Density", "Overcrowded - Gate Restricted"));
        g3ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        g3ColZone.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSubjectOrPerson()));
        g3ColDetails.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetails()));
        g3ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        g3CrowdTable.setItems(FXCollections.observableArrayList(readList("security_logs.bin")));
    }

    @FXML
    public void handleG3LogCrowdControl(ActionEvent actionEvent) {
        String zone = g3ZoneField.getText().trim();
        String count = g3HeadcountField.getText().trim();
        String density = g3DensityCombo.getValue();
        if (zone.isEmpty() || count.isEmpty() || density == null) return;

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("CRD-" + (1001 + logs.size()), "CrowdControl", zone, "Est. Count: " + count, density));
        writeList("security_logs.bin", logs);

        g3CrowdTable.setItems(FXCollections.observableArrayList(logs));
        g3ZoneField.clear();
        g3HeadcountField.clear();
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
```[cite: 15]
