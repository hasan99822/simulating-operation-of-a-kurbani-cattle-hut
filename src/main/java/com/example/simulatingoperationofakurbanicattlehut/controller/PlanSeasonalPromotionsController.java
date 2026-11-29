package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.model.SeasonalPromotion;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import com.sun.javafx.charts.Legend;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class PlanSeasonalPromotionsController {
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer, String> titleTC;
    @javafx.fxml.FXML
    private TextField PromotionTitleTF;
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer, String> statusTC;
    @javafx.fxml.FXML
    private TableView<MarketingOfficer> tableview;
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer, String> idTC;
    @javafx.fxml.FXML
    private TextField ObjectiveTF;
    @javafx.fxml.FXML
    private TextField PromotionalPeriodTF;
    @javafx.fxml.FXML
    private TextArea PlannedActivitiesTA;
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer, String> periodTC;
    @javafx.fxml.FXML
    private Label statusLabel;

    private ArrayList<SeasonalPromotion> promoList;
    private Alert a;

    @javafx.fxml.FXML
    public void initialize(Legend promotionTable) {
        promoList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);

        idTC.setCellValueFactory(new PropertyValueFactory<>("promotionId"));
        titleTC.setCellValueFactory(new PropertyValueFactory<>("title"));
        periodTC.setCellValueFactory(new PropertyValueFactory<>("promotionalPeriod"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        promoList = new ArrayList<>(FileStorageHelper.readList("data/promotions.bin"));
        promotionTable.setItems(FXCollections.observableArrayList(promoList));
    }

    @javafx.fxml.FXML
    public void SavePlanOA(ActionEvent actionEvent) {
        if (PromotionTitleTF.getText().isEmpty() || PromotionTitleTF.getText().isEmpty()) {
            a.setContentText("Title and Period are required!");
            a.show();
            return;
        }

        List<? extends Object> promoList;
        int id = 100 + promoList.size() + 1;
        SeasonalPromotion obj1 = new SeasonalPromotion(
                id,
                PromotionTitleTF.getText(),
                ObjectiveTF.getText(),
                PromotionalPeriodTF.getText(),
                PlannedActivitiesTA.getText(),
                null,
                "Not Set",
                "Draft"
        );
        promoList.add(obj1);
        FileStorageHelper.writeList("data/promotions.bin", promoList);

        ListView<?> promotionTable;
        promotionTable.setItems(FXCollections.observableArrayList(promoList));
        statusLabel.setText("Saved Plan: " + id);
    }
}

