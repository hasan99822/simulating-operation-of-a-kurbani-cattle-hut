package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailyHealthAuditController {
    @FXML private TextArea g8AuditPreviewArea;
    @FXML private TableView<DailyHealthAudit> g8AuditTable;
    @FXML private TableColumn<DailyHealthAudit, String> g8ColAuditId, g8ColDate;
    @FXML private TableColumn<DailyHealthAudit, Number> g8ColInsp, g8ColApp, g8ColQuar, g8ColRej;

    @FXML
    public void initialize() {
        g8ColAuditId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAuditId()));
        g8ColDate.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAuditDate().toString()));
        g8ColInsp.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getTotalInspected()));
        g8ColApp.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getTotalApproved()));
        g8ColQuar.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getTotalQuarantined()));
        g8ColRej.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getTotalRejected()));
        g8AuditTable.setItems(FXCollections.observableArrayList(readList("daily_audits.bin")));
    }

    @FXML
    public void handleG8PreviewAudit(ActionEvent actionEvent) {
        List<CattleHealthRecord> all = readList("cattle_health.bin");
        int app = (int) all.stream().filter(r -> "Approved".equalsIgnoreCase(r.getClearanceStatus())).count();
        int quar = (int) all.stream().filter(r -> "Quarantined".equalsIgnoreCase(r.getClearanceStatus())).count();
        int rej = (int) all.stream().filter(r -> "Rejected".equalsIgnoreCase(r.getClearanceStatus())).count();
        g8AuditPreviewArea.setText("Date: " + LocalDate.now() + "\nInspected: " + all.size()
                + " | Approved: " + app + " | Quarantined: " + quar + " | Rejected: " + rej);
    }

    @FXML
    public void handleG8LockAudit(ActionEvent actionEvent) {
        List<CattleHealthRecord> all = readList("cattle_health.bin");
        int app = (int) all.stream().filter(r -> "Approved".equalsIgnoreCase(r.getClearanceStatus())).count();
        int quar = (int) all.stream().filter(r -> "Quarantined".equalsIgnoreCase(r.getClearanceStatus())).count();
        int rej = (int) all.stream().filter(r -> "Rejected".equalsIgnoreCase(r.getClearanceStatus())).count();

        List<DailyHealthAudit> audits = readList("daily_audits.bin");
        audits.add(new DailyHealthAudit("AUD-" + LocalDate.now() + "-" + (audits.size() + 1),
                LocalDate.now(), "2430932", all.size(), app, quar, rej));
        writeList("daily_audits.bin", audits);
        g8AuditTable.setItems(FXCollections.observableArrayList(audits));
        g8AuditPreviewArea.appendText("\n[LOCKED & SUBMITTED]");
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> readList(String path) {
        File f = new File(path);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            return (List<T>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private <T> void writeList(String path, List<T> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) {
            out.writeObject(list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
