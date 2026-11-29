package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.util.ArrayList;

public class CurateFeaturedHighlightsController {
    @javafx.fxml.FXML
    private CheckBox MarkasFeaturedCB;
    @javafx.fxml.FXML
    private TextField HighlightPositionTF;
    @javafx.fxml.FXML
    private ComboBox<MarketingOfficer> noticeCMB;
    @javafx.fxml.FXML
    private Label statusLabel;
    ArrayList<MarketingOfficer> MarketingOfficer;
    ArrayList<MarketingOfficer> list = new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));
    Alert a;
    @javafx.fxml.FXML
    public void initialize(){
        list = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        list = new ArrayList<>(FileStorageHelper.readList("data/notices.bin"));
        noticeCMB.setItems(FXCollections.observableArrayList(list));
    }

    @javafx.fxml.FXML
    public void SaveHighlightsOA(ActionEvent actionEvent) {
        public void saveHighlightsOA(ActionEvent actionEvent) {
            if (noticeCMB.getValue() == null) {
                a.setContentText("Please select a notice!");
                a.show();
                return;
            }

            int pos = 1;
            if (!HighlightPositionTF.getText().isEmpty()) {
                pos = Integer.parseInt(HighlightPositionTF.getText());
            }

            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getName() == noticeCMB.getValue().getName()) {
                    list.get(i).setFeatured(MarkasFeaturedCB.isSelected());
                    list.get(i).setHighlightPosition(pos);
                }
            }
            FileStorageHelper.writeList("data/notices.bin", list);
            statusLabel.setText("Highlight updated!");
        }
    }
    }
