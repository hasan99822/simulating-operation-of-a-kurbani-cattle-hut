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

public class IncidentAndLostItemLogController {
    @FXML private ComboBox<String> g6CategoryCombo;
    @FXML private TextField g6ItemOrPersonField, g6DescriptionField;
    @FXML private TableView<SecurityLogEntry> g6IncidentTable;
    @FXML private TableColumn<SecurityLogEntry, String> g6ColId, g6ColCat, g6ColSubject, g6ColDesc, g6ColStatus;

    @FXML
    public void initialize() {
        g6CategoryCombo.setItems(FXCollections.observableArrayList(
                "Lost Item", "Found Item", "Security Incident", "Medical Emergency"
        ));
        g6ColId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        g6ColCat.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEventType()));
        g6ColSubject.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSubjectOrPerson()));
        g6ColDesc.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetails()));
        g6ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        g6IncidentTable.setItems(FXCollections.observableArrayList(readList("security_logs.bin")));
    }

    @FXML
    public void handleG6SubmitIncident(ActionEvent actionEvent) {
        String cat = g6CategoryCombo.getValue();
        String subject = g6ItemOrPersonField.getText().trim();
        String desc = g6DescriptionField.getText().trim();
        if (cat == null || subject.isEmpty() || desc.isEmpty()) return;

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("INC-" + (701 + logs.size()), cat, subject, desc, "Open"));
        writeList("security_logs.bin", logs);

        g6IncidentTable.setItems(FXCollections.observableArrayList(logs));
        g6ItemOrPersonField.clear();
        g6DescriptionField.clear();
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
