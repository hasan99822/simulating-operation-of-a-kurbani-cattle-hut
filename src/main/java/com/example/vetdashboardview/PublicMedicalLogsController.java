package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;
import java.util.stream.Collectors;

public class PublicMedicalLogsController {
    @FXML private ComboBox<String> g4CattleCombo;
    @FXML private TextField g4ScoreField, g4VitaminField, g4PublicNotesField;
    @FXML private Label g4StatusLabel;

    @FXML
    public void initialize() {
        List<CattleHealthRecord> records = FileManager.loadList(FileManager.CATTLE_HEALTH_FILE);
        g4CattleCombo.setItems(FXCollections.observableArrayList(
                records.stream().map(CattleHealthRecord::getCattleId).collect(Collectors.toList())));
    }

    @FXML
    public void handleG4SaveMedicalLog(ActionEvent actionEvent) {
        String cid = g4CattleCombo.getValue();
        if (cid == null) return;
        try {
            int score = Integer.parseInt(g4ScoreField.getText().trim());
            if (score < 1 || score > 100) {
                g4StatusLabel.setText("Health score must be between 1 and 100.");
                return;
            }
            List<CattleHealthRecord> all = FileManager.loadList(FileManager.CATTLE_HEALTH_FILE);
            for (CattleHealthRecord r : all) {
                if (r.getCattleId().equals(cid)) {
                    r.setHealthScore(score);
                    r.setVitaminDetails(g4VitaminField.getText().trim());
                    r.setPublicVetNotes(g4PublicNotesField.getText().trim());
                }
            }
            FileManager.saveList(FileManager.CATTLE_HEALTH_FILE, all);
            g4StatusLabel.setText("Public medical log & score (" + score + "/100) saved for " + cid);
        } catch (NumberFormatException e) {
            g4StatusLabel.setText("Enter a valid integer health score.");
        }
    }
}
