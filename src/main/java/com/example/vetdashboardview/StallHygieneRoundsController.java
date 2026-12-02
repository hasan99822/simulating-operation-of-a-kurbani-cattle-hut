package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.FileManager;
import com.example.simulatingoperationofakurbanicattlehut.StallHygieneReport;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.List;

public class StallHygieneRoundsController {

    @FXML private TextField g5ZoneField;
    @FXML private TextField g5ScoreField;
    @FXML private ComboBox<String> g5VentCombo;
    @FXML private TextField g5RandomCheckField;

    @FXML private TableView<StallHygieneReport> g5HygieneTable;
    @FXML private TableColumn<StallHygieneReport, String> g5ColId;
    @FXML private TableColumn<StallHygieneReport, String> g5ColZone;
    @FXML private TableColumn<StallHygieneReport, Number> g5ColScore;
    @FXML private TableColumn<StallHygieneReport, String> g5ColVent;
    @FXML private TableColumn<StallHygieneReport, String> g5ColCheck;

    @FXML
    public void initialize() {
        if (g5VentCombo != null) {
            g5VentCombo.setItems(FXCollections.observableArrayList(
                    "Optimal Airflow", "Moderate", "Poor - Action Needed"
            ));
        }

        if (g5ColId != null) {
            g5ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getReportId()));
            g5ColZone.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getZoneOrStallId()));
            g5ColScore.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getHygieneScore()));
            g5ColVent.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getVentilationStatus()));
            g5ColCheck.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRandomCheckResult()));
        }

        refreshTable();
    }

    @FXML
    public void handleG5SubmitHygiene(ActionEvent actionEvent) {
        String zone = (g5ZoneField != null) ? g5ZoneField.getText().trim() : "";
        String scoreText = (g5ScoreField != null) ? g5ScoreField.getText().trim() : "";
        String vent = (g5VentCombo != null) ? g5VentCombo.getValue() : null;
        String randomCheck = (g5RandomCheckField != null) ? g5RandomCheckField.getText().trim() : "";

        if (zone.isEmpty() || scoreText.isEmpty() || vent == null || randomCheck.isEmpty()) {
            showAlert("Validation Error", "Please fill in Zone/Stall, Hygiene Score (1-10), Ventilation Status, and Random Check Result.");
            return;
        }

        try {
            int score = Integer.parseInt(scoreText);
            if (score < 1 || score > 10) {
                showAlert("Validation Error", "Hygiene Score must be between 1 and 10.");
                return;
            }

            List<StallHygieneReport> list = FileManager.loadList(FileManager.STALL_HYGIENE_FILE);
            String id = "HYG-" + (100 + list.size() + 1);
            list.add(new StallHygieneReport(id, zone, score, vent, randomCheck));
            FileManager.saveList(FileManager.STALL_HYGIENE_FILE, list);

            refreshTable();
            g5ZoneField.clear();
            g5ScoreField.clear();
            g5RandomCheckField.clear();
        } catch (NumberFormatException e) {
            showAlert("Validation Error", "Hygiene Score must be a valid integer (1-10).");
        }
    }

    private void refreshTable() {
        if (g5HygieneTable != null) {
            g5HygieneTable.setItems(FXCollections.observableArrayList(
                    FileManager.loadList(FileManager.STALL_HYGIENE_FILE)
            ));
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}}