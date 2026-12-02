package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.Cattle;
import com.example.simulatingoperationofakurbanicattlehut.model.Order;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class PurchaseCattleController {
    @javafx.fxml.FXML
    private TextField BuyerIDTF;
    @javafx.fxml.FXML
    private Label totalAmountLabel;
    @javafx.fxml.FXML
    private ComboBox<String> fulfillmentCMB;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> cattleCMB;

    private ArrayList<Order> orderList;
    private Alert a;

    @javafx.fxml.FXML
    public void initialize(){
        orderList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        orderList = new ArrayList<>(FileStorageHelper.readList("data/orders.bin"));

        ArrayList<Cattle> all = new ArrayList<>(FileStorageHelper.readList("data/cattle.bin"));
        ArrayList<Cattle> available = new ArrayList<>();
        for (int i = 0; i < all.size(); i++) {
            if (!all.get(i).getAvailabilityStatus().equals("Sold")) {
                available.add(all.get(i));
            }
        }
        cattleCMB.setItems(FXCollections.observableArrayList(available));
        fulfillmentCMB.getItems().addAll("Self-Pickup", "Home Delivery (+2000 BDT)");
    }
    @javafx.fxml.FXML
    public void PlaceOrderOA(ActionEvent actionEvent) {
            if (BuyerIDTF.getText().isEmpty() || cattleCMB.getValue() == null || fulfillmentCMB.getValue() == null) {
                a.setContentText("Please fill all order fields!");
                a.show();
                return;
            }

            double total = cattleCMB.getValue().replace();
            if (fulfillmentCMB.getValue().contains("Home Delivery")) {
                total = total + 2000;
            }
            totalAmountLabel.setText(total + " BDT");

            int orderId = 2000 + orderList.size() + 1;
            int buyerId = Integer.parseInt(BuyerIDTF.getText());
            Order obj1 = new Order(
                    orderId,
                    buyerId,
                    cattleCMB.getValue().getcattleId(),
                    total,
                    fulfillmentCMB.getValue(),
                    "Pending",
                    "Placed"
            );
            orderList.add(obj1);
            FileStorageHelper.writeList("data/orders.bin", orderList);

            ArrayList<Cattle> allCattle = new ArrayList<>(FileStorageHelper.readList("data/cattle.bin"));
            for (int i = 0; i < allCattle.size(); i++) {
                if (allCattle.get(i).getCattleId() != cattleCMB.getValue().getcattleId()) {
                    continue;
                }
                allCattle.get(i).setAvailabilityStatus("Sold");
            }
            FileStorageHelper.writeList("data/cattle.bin", allCattle);

            statusLabel.setText("Order Placed! ID: " + orderId);
        }
    }
