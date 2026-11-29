package com.example.simulatingoperationofakurbanicattlehut.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class DigitalShopperDashboardController {

    @javafx.fxml.FXML
    private Button openViewCattleDetailsOA;
    @javafx.fxml.FXML
    private Button openPurchaseCattleOA;
    @javafx.fxml.FXML
    private Button openTrackOrderDeliveryOA;
    @javafx.fxml.FXML
    private AnchorPane main;
    @javafx.fxml.FXML
    private Button openBookCattleOA;
    @javafx.fxml.FXML
    private Button openBuyerRegistrationOA;
    @javafx.fxml.FXML
    private Button openMakeOnlinePaymentOA;
    @javafx.fxml.FXML
    private Button openSearchFilterCattleOA;
    @javafx.fxml.FXML
    private Button handleLogoutOA;
    @javafx.fxml.FXML
    private Button openRequestDeliveryOA;
    private Alert a;

    @javafx.fxml.FXML
    public void initialize() {
        a = new Alert(Alert.AlertType.ERROR);

        openBuyerRegistrationOA.setOnAction(e -> loadPage("BuyerRegistration.fxml"));
        openSearchFilterCattleOA.setOnAction(e -> loadPage("SearchFilterCattle.fxml"));
        openViewCattleDetailsOA.setOnAction(e -> loadPage("ViewCattleDetails.fxml"));
        openBookCattleOA.setOnAction(e -> loadPage("BookCattle.fxml"));
        openPurchaseCattleOA.setOnAction(e -> loadPage("PurchaseCattle.fxml"));
        openMakeOnlinePaymentOA.setOnAction(e -> loadPage("MakeOnlinePayment.fxml"));
        openRequestDeliveryOA.setOnAction(e -> loadPage("RequestDelivery.fxml"));
        openTrackOrderDeliveryOA.setOnAction(e -> loadPage("TrackOrderDelivery.fxml"));

        handleLogoutOA.setOnAction(e -> {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/com/example/simulatingoperationofakurbanicattlehut/view/MarketingOfficerDashboard.fxml"));
                Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception ex) {
                a.setContentText("Error switching dashboard!");
                a.show();
                ex.printStackTrace();
            }
        });
    }
    private void loadPage(String fxmlFile) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource("/com/example/simulatingoperationofakurbanicattlehut/view/" + fxmlFile));
            main.getChildren().setAll(view);
        } catch (Exception e) {
            a.setContentText("Could not load " + fxmlFile);
            a.show();
            e.printStackTrace();
        }
    }
}
