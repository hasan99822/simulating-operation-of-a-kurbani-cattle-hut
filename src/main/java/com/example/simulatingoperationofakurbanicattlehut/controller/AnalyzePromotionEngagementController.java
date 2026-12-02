package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class AnalyzePromotionEngagementController {
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer,Integer> OfferIdTC;
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer,Integer> RateTC;
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer,String> ViewsTC;
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer,String> ClicksTC;
    @javafx.fxml.FXML
    private TableColumn<MarketingOfficer,String> OfferTypeTC;
    @javafx.fxml.FXML
    private TableView<MarketingOfficer> tableview;
    @javafx.fxml.FXML
    private Label statusLabel;
    private TableView<MarketingOfficer> engagementTable;

    ArrayList<MarketingOfficer> MarketingOfficer;
    Alert a;

    ArrayList<MarketingOfficer> list = new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));
        @javafx.fxml.FXML
        public void initialize() {
            list = new ArrayList<>();
            OfferIdTC.setCellValueFactory(new PropertyValueFactory<>("offerId"));
            OfferTypeTC.setCellValueFactory(new PropertyValueFactory<>("offerType"));
            ViewsTC.setCellValueFactory(new PropertyValueFactory<>("viewsCount"));
            ClicksTC.setCellValueFactory(new PropertyValueFactory<>("clicksCount"));
            RateTC.setCellValueFactory(new PropertyValueFactory<>("engagementRate"));
            RefreshMetricsOA(null);
        }
    @javafx.fxml.FXML
    public void RefreshMetricsOA(ActionEvent actionEvent) {
        ArrayList<MarketingOfficer> list= new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));
        engagementTable.setItems(FXCollections.observableArrayList(list));
        statusLabel.setText("Total offers loaded: " + list.size());
    }
    }

