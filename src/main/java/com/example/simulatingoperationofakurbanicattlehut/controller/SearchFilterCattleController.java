package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.Cattle;
import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.SeasonalPromotion;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class SearchFilterCattleController {
    @javafx.fxml.FXML
    private TextField minWeightTF;
    @javafx.fxml.FXML
    private TableColumn<DigitalShopper, String> priceTC;
    @javafx.fxml.FXML
    private ComboBox<String> breedCMB;
    @javafx.fxml.FXML
    private TextField maxPriceTF;
    @javafx.fxml.FXML
    private TableColumn<DigitalShopper, String> statusTC;
    @javafx.fxml.FXML
    private TableView<DigitalShopper> tableView;
    @javafx.fxml.FXML
    private TableColumn<DigitalShopper, String> breedTC;
    @javafx.fxml.FXML
    private TableColumn<DigitalShopper, String> idTC;
    @javafx.fxml.FXML
    private TableColumn<DigitalShopper, String> weightTC;
    @javafx.fxml.FXML
    private Label statusLabel;

    private ArrayList<Cattle> cattleList;
    private Alert a;

    @javafx.fxml.FXML
    public void initialize() {
        cattleList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);

        breedCMB.getItems().addAll("All", "Deshi", "Sahiwal", "Australian", "Friesian");
        breedCMB.setValue("All");

        idTC.setCellValueFactory(new PropertyValueFactory<>("cattleId"));
        breedTC.setCellValueFactory(new PropertyValueFactory<>("breed"));
        weightTC.setCellValueFactory(new PropertyValueFactory<>("weightKg"));
        priceTC.setCellValueFactory(new PropertyValueFactory<>("price"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("availabilityStatus"));

        cattleList = new ArrayList<>(FileStorageHelper.readList("data/cattle.bin"));
        if (cattleList.isEmpty()) {
            cattleList.add(new Cattle(101, "Deshi", 28, 240.0, 115000.0, "Vaccinated", "Available"));
            cattleList.add(new Cattle(102, "Sahiwal", 32, 350.0, 185000.0, "Vet Checked", "Available"));
            cattleList.add(new Cattle(103, "Australian", 36, 480.0, 260000.0, "Vet Checked", "Available"));
            cattleList.add(new Cattle(104, "Friesian", 30, 410.0, 210000.0, "Healthy", "Available"));
            FileStorageHelper.writeList("data/cattle.bin", cattleList);
        }
        cattleTable.setItems(FXCollections.observableArrayList(cattleList));
    }

    @javafx.fxml.FXML
    public void resetOA(ActionEvent actionEvent) {
        double maxPrice = 99999999;
        double minWeight = 0;

        if (!maxPriceTF.getText().isEmpty()) {
            maxPrice = Double.parseDouble(maxPriceTF.getText());
        }
        if (!minWeightTF.getText().isEmpty()) {
            minWeight = Double.parseDouble(minWeightTF.getText());
        }

        ArrayList<Cattle> filteredList = new ArrayList<>();
        for (int i = 0; i < cattleList.size(); i++) {
            Cattle c = cattleList.get(i);
            boolean breedOk = breedCMB.getValue().equals("All") || c.getBreed().equals(breedCMB.getValue());
            if (breedOk && c.getPrice() <= maxPrice && c.getWeightKg() >= minWeight) {
                filteredList.add(c);
            }
        }
        cattleTable.setItems(FXCollections.observableArrayList(filteredList));
        statusLabel.setText("Total Found: " + filteredList.size());
    }


    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
        breedCMB.setValue("All");
        maxPriceTF.clear();
        minWeightTF.clear();
        cattleTable.setItems(FXCollections.observableArrayList(cattleList));
        statusLabel.setText("Reset Done.");
    }
}
