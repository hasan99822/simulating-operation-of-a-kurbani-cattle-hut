package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;
import java.util.stream.Collectors;

public class QuarantineTreatmentController {
    @FXML private ComboBox<String> g6CattleCombo, g6RecoveryCombo;
    @FXML private TextField g6PenField, g6MedField, g6DosageField;
    @FXML private TableView<QuarantineTreatment> g6TreatmentTable;
    @FXML private TableColumn<QuarantineTreatment, String> g6ColTreatId, g6ColCatId, g6ColPen, g6ColMed, g6ColDose, g6ColStatus;

    @FXML
    public void initialize() {
        g6RecoveryCombo.setItems(FXCollections.observableArrayList("Under Observation", "Recovering", "Cleared"));
        g6ColTreatId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTreatmentId()));
        g6ColCatId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCattleId()));
        g6ColPen.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPenId()));
        g6ColMed.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMedicationName()));
        g6ColDose.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDosage()));
        g6ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRecoveryStatus()));
        refreshData();
    }

    @FXML
    public void handleG6SaveTreatment(ActionEvent actionEvent) {
        String cid = g6CattleCombo.getValue();
        String recovery = g6RecoveryCombo.getValue();
        if (cid == null || recovery == null || g6PenField.getText().isBlank() || g6MedField.getText().isBlank()) return;

        List<QuarantineTreatment> list = FileManager.loadList(FileManager.QUARANTINE_FILE);
        list.add(new QuarantineTreatment("TRT-" + (201 + list.size()), cid,
                g6PenField.getText().trim(), g6MedField.getText().trim(), g6DosageField.getText().trim(), recovery));
        FileManager.saveList(FileManager.QUARANTINE_FILE, list);
        refreshData();
    }

    private void refreshData() {
        List<CattleHealthRecord> records = FileManager.loadList(FileManager.CATTLE_HEALTH_FILE);
        g6CattleCombo.setItems(FXCollections.observableArrayList(
                records.stream().map(CattleHealthRecord::getCattleId).collect(Collectors.toList())));
        g6TreatmentTable.setItems(FXCollections.observableArrayList(FileManager.loadList(FileManager.QUARANTINE_FILE)));
    }
}