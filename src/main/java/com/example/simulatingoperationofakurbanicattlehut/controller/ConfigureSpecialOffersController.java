package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.model.SpecialOffer;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.util.ArrayList;

public class ConfigureSpecialOffersController {
    @javafx.fxml.FXML
    private Label StatusLabel;
    @javafx.fxml.FXML
    private ListView offersListView;
    @javafx.fxml.FXML
    private TextField conditionsTF;
    @javafx.fxml.FXML
    private TextField validityTF;
    @javafx.fxml.FXML
    private ComboBox<MarketingOfficer> offerTypeCMB;

    ArrayList<DigitalShopper> DigitalShopper;
    A
    ArrayList<MarketingOfficer> list = new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));

    @javafx.fxml.FXML
    public void initialize() {
        list = new ArrayList<>();


        offerTypeCMB.getItems().addAll("Early Bird 5% Off", "Free Delivery", "Bulk Discount", "Cashback");
        list = new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));
        offersListView.setItems(FXCollections.observableArrayList(list));
    }


    @javafx.fxml.FXML
    public void ActivateOfferOA(ActionEvent actionEvent) {
        if (offerTypeCMB.getValue() == null || conditionsTF.getText().isEmpty()) {
            a.setContentText("Please fill offer details!");
            a.show();
            return;
        }

        int id = 50 + list.size() + 1;
        SpecialOffer obj1 = new SpecialOffer(
                id,
                offerTypeCMB.getValue(),
                conditionsTF.getText(),
                validityTF.getText(),
                "Banner.png",
                "Promo",
                "Eid",
                120,
                30
        );
        list.add(obj1);
        FileStorageHelper.writeList("data/offers.bin", list);

        offersListView.setItems(FXCollections.observableArrayList(list));
        StatusLabel.setText("Offer Activated: " + id);
    }
    }
