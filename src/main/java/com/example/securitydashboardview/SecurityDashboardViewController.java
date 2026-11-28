package com.example.securitydashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SecurityDashboardViewController {
    @FXML private TableView<SecurityLogEntry> securityLogTable;
    @FXML private TableColumn<SecurityLogEntry, String> colLogId, colType, colSubject, colDetails, colStatus;

    @FXML
    public void initialize() {
        if (colLogId != null) {
            colLogId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
            colType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEventType()));
            colSubject.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSubjectOrPerson()));
            colDetails.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetails()));
            colStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        }
        refreshSecurityTable(null);
    }

    @FXML
    public void refreshSecurityTable(ActionEvent actionEvent) {
        if (securityLogTable != null) {
            securityLogTable.setItems(FXCollections.observableArrayList(readList("security_logs.bin")));
        }
    }

    @FXML
    public void handleLogout(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/simulatingoperationofakurbanicattlehut/hello-view.fxml"));
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> readList(String path) {
        File f = new File(path);
        if (!f.exists()) return new ArrayList<>();
