package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.Cattle;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.ArrayList;

public class ViewCattleDetailsController {
    @javafx.fxml.FXML
    private TextArea detailsTA;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private ComboBox cattleCMB;

    private ArrayList<Cattle> cattleList;
    private Alert a;

    @javafx.fxml.FXML
    public void initialize(){
        cattleList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        cattleList = new ArrayList<>(FileStorageHelper.readList("data/cattle.bin"));
        cattleCMB.setItems(FXCollections.observableArrayList(cattleList));
    }

    @javafx.fxml.FXML
    public void viewDetailsOA(ActionEvent actionEvent) {
        Cattle c = cattleCMB.getValue();
        if (c == null) {
            a.setContentText("Please select a cattle!");
            a.show();
            return;
        }

        detailsTA.setText(
                "Cattle ID: " + c.getCattleId() + "\n" +
                        "Breed: " + c.getBreed() + "\n" +
                        "Age: " + c.getAgeMonths() + " Months\n" +
                        "Weight: " + c.getWeightKg() + " KG\n" +
                        "Price: " + c.getPrice() + " BDT\n" +
                        "Health: " + c.getHealthStatus() + "\n" +
                        "Status: " + c.getAvailabilityStatus()
        );
        statusLabel.setText("Details loaded.");
    }
    }
