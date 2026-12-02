package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StallHygieneRoundsController {
    @FXML private TextField g5ZoneField, g5ScoreField, g5RandomCheckField;
    @FXML private ComboBox<String> g5VentCombo;
    @FXML private TableView<StallHygieneReport> g5HygieneTable;
    @FXML private TableColumn<StallHygieneReport, String> g5ColId, g5ColZone, g5ColVent, g5ColCheck;
    @FXML private TableColumn<StallHygieneReport, Number> g5ColScore;

    @FXML
    public void initialize() {
        g5VentCombo.setItems(FXCollections.observableArrayList("Optimal Airflow", "Moderate", "Poor - Action Needed"));
        g5ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getReportId()));
        g5ColZone.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getZoneOrStallId()));
        g5ColScore.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getHygieneScore()));
        g5ColVent.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getVentilationStatus()));
        g5ColCheck.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRandomCheckResult()));
        g5HygieneTable.setItems(FXCollections.observableArrayList(readList("stall_hygiene.bin")));
    }

    @FXML
    public void handleG5SubmitHygiene(ActionEvent actionEvent) {
        String zone = g5ZoneField.getText().trim(), vent = g5VentCombo.getValue(), check = g5RandomCheckField.getText().trim();
        if (zone.isEmpty() || vent == null || check.isEmpty()) return;
        try {
            int score = Integer.parseInt(g5ScoreField.getText().trim());
            if (score < 1 || score > 10) return;
            List<StallHygieneReport> list = readList("stall_hygiene.bin");
            list.add(new StallHygieneReport("HYG-" + (101 + list.size()), zone, score, vent, check));
            writeList("stall_hygiene.bin", list);
            g5HygieneTable.setItems(FXCollections.observableArrayList(list));
            g5ZoneField.clear(); g5ScoreField.clear(); g5RandomCheckField.clear();
        } catch (NumberFormatException ignored) {}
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
