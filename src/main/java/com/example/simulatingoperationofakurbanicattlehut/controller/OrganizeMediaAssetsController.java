package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class OrganizeMediaAssetsController {
    @javafx.fxml.FXML
    private ComboBox<MarketingOfficer> categoryCMB;
    @javafx.fxml.FXML
    private TextField MediaAssetNameTF;
    @javafx.fxml.FXML
    private TextField tagsTF;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private ComboBox<MarketingOfficer> offerCMB;

    ArrayList<MarketingOfficer> MarketingOfficer;
    Alert a;
    @javafx.fxml.FXML
    public void SaveMediaAssetOA(ActionEvent actionEvent) {

        ArrayList<MarketingOfficer> list= new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));

        if (offerCMB.getValue() == null && MediaAssetNameTF.getText().isEmpty() && categoryCMB.getValue() == null) {
            a.setContentText("Please fill all media fields!");
            a.show();
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getOfferId() == offerCMB.getValue()) {
                list.get(i).setMediaAssetName(MediaAssetNameTF.getText());
                list.get(i).setMediaCategory(categoryCMB.getValue());
                list.get(i).setTags(tagsTF.getText());
            }
        }
        FileStorageHelper.writeList("data/offers.bin", list);
        statusLabel.setText("Media saved!");
    }
    }

