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

public class LoadingBayTrafficAndLogsController {
    @FXML private TextField g8VehicleNoField, g8BayNoField;
    @FXML private ComboBox<String> g8DirectionCombo;
    @FXML private TableView<SecurityLogEntry> g8TrafficTable;
    @FXML private TableColumn<SecurityLogEntry, String> g8ColId, g8ColVehicle, g8ColDetails, g8ColStatus;

    @FXML
    public void initialize() {
        g8DirectionCombo.setItems(FXCollections.observableArrayList("Inbound (Unloading)", "Outbound (Loaded)"));
        g8ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        g8ColVehicle.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSubjectOrPerson()));
        g8ColDetails.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetails()));
        g8ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        g8TrafficTable.setItems(FXCollections.observableArrayList(readList("security_logs.bin")));
    }

    @FXML
    public void handleG8LogTraffic(ActionEvent actionEvent) {
        String vehicle = g8VehicleNoField.getText().trim();
        String bay = g8BayNoField.getText().trim();
        String dir = g8DirectionCombo.getValue();
        if (vehicle.isEmpty() || bay.isEmpty() || dir == null) return;

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("TRF-" + (601 + logs.size()), "LoadingBay", vehicle, "Bay " + bay + " | " + dir, "Logged"));
        writeList("security_logs.bin", logs);

        g8TrafficTable.setItems(FXCollections.observableArrayList(logs));
        g8VehicleNoField.clear();
        g8BayNoField.clear();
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
