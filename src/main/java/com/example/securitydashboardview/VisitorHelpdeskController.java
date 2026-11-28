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

public class VisitorHelpdeskController {
    @FXML private TextField g4VisitorNameField, g4QueryField;
    @FXML private ComboBox<String> g4IssueTypeCombo;
    @FXML private TableView<SecurityLogEntry> g4HelpdeskTable;
    @FXML private TableColumn<SecurityLogEntry, String> g4ColLogId, g4ColVisitor, g4ColIssue, g4ColStatus;

    @FXML
    public void initialize() {
        g4IssueTypeCombo.setItems(FXCollections.observableArrayList(
                "Lost Ticket / Gate Pass", "Zone Direction", "Cattle Verification", "General Inquiry"
        ));
        g4ColLogId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        g4ColVisitor.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSubjectOrPerson()));
        g4ColIssue.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetails()));
        g4ColStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        g4HelpdeskTable.setItems(FXCollections.observableArrayList(readList("security_logs.bin")));
    }

    @FXML
    public void handleG4ResolveHelpdesk(ActionEvent actionEvent) {
        String name = g4VisitorNameField.getText().trim();
        String issue = g4IssueTypeCombo.getValue();
        String query = g4QueryField.getText().trim();
        if (name.isEmpty() || issue == null || query.isEmpty()) return;

        List<SecurityLogEntry> logs = readList("security_logs.bin");
        logs.add(new SecurityLogEntry("HLP-" + (301 + logs.size()), "Helpdesk", name, issue + ": " + query, "Resolved"));
        writeList("security_logs.bin", logs);

        g4HelpdeskTable.setItems(FXCollections.observableArrayList(logs));
        g4VisitorNameField.clear();
        g4QueryField.clear();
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
