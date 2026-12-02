package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class EntryInspectionController {
    @FXML private TextField g1BatchField, g1TempField, g1NotesField;
    @FXML private TableView<CattleHealthRecord> g1CattleTable;
    @FXML private TableColumn<CattleHealthRecord, String> g1ColId, g1ColTag, g1ColBreed, g1ColTemp, g1ColObs, g1ColStatus;
    @FXML private Label g1StatusLabel;

    @FXML
    public void initialize() {
        g1ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCattleId()));
        g1ColTag.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEarTagNumber()));
        g1ColBreed.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getBreed()));
        g1ColTemp.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getBodyTempF())));
        g1ColObs.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPhysicalObservation()));
        g1ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getClearanceStatus()));
        g1CattleTable.setItems(FXCollections.observableArrayList(FileManager.loadList(FileManager.CATTLE_HEALTH_FILE)));
    }

    @FXML
    public void handleG1FetchBatch(ActionEvent actionEvent) {
        String batch = g1BatchField.getText().trim();
        List<CattleHealthRecord> list = FileManager.loadList(FileManager.CATTLE_HEALTH_FILE);
        if (!batch.isEmpty()) {
            list = list.stream().filter(r -> r.getTransportBatchId().equalsIgnoreCase(batch)).collect(Collectors.toList());
        }
        g1CattleTable.setItems(FXCollections.observableArrayList(list));
    }

    @FXML
    public void handleG1SubmitInspection(ActionEvent actionEvent) {
        CattleHealthRecord selected = g1CattleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            g1StatusLabel.setText("Select a cattle head from the table first.");
            return;
        }
        try {
            double temp = Double.parseDouble(g1TempField.getText().trim());
            List<CattleHealthRecord> all = FileManager.loadList(FileManager.CATTLE_HEALTH_FILE);
            for (CattleHealthRecord r : all) {
                if (r.getCattleId().equals(selected.getCattleId())) {
                    r.setBodyTempF(temp);
                    r.setPhysicalObservation(g1NotesField.getText().trim());
                    r.setLastUpdated(LocalDateTime.now());
                }
            }
            FileManager.saveList(FileManager.CATTLE_HEALTH_FILE, all);
            g1CattleTable.setItems(FXCollections.observableArrayList(all));
            g1StatusLabel.setText("Saved inspection for " + selected.getCattleId());
        } catch (NumberFormatException e) {
            g1StatusLabel.setText("Invalid body temperature.");
        }
    }
}

