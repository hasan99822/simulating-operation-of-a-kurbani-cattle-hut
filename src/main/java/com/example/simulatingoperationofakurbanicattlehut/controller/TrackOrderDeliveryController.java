package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DeliveryRequest;
import com.example.simulatingoperationofakurbanicattlehut.model.Order;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class TrackOrderDeliveryController {
    @javafx.fxml.FXML
    private TextField EnterOrderIdTF;
    @javafx.fxml.FXML
    private TextArea trackingOutputTA;
    @javafx.fxml.FXML
    private Label statusLabel;

    private Alert a;

    @javafx.fxml.FXML
    public void initialize(){
        a = new Alert(Alert.AlertType.ERROR);
    }

    @javafx.fxml.FXML
    public void TrackOA(ActionEvent actionEvent) {
        if (EnterOrderIdTF.getText().isEmpty()) {
            a.setContentText("Enter an Order ID!");
            a.show();
            return;
        }

        int searchId = Integer.parseInt(EnterOrderIdTF.getText());
        ArrayList<Order> orders = new ArrayList<>(FileStorageHelper.readList("data/orders.bin"));
        ArrayList<DeliveryRequest> deliveries = new ArrayList<>(FileStorageHelper.readList("data/deliveries.bin"));
        String info = "";
        boolean found = false;

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderId() == searchId) {
                info += "Order ID: " + orders.get(i).getOrderId() + "\n" +
                        "Cattle ID: " + orders.get(i).getCattleId() + "\n" +
                        "Payment: " + orders.get(i).getPaymentStatus() + "\n" +
                        "Status: " + orders.get(i).getOrderStatus() + "\n\n";
                found = true;
            }
        }

        for (int i = 0; i < deliveries.size(); i++) {
            if (deliveries.get(i).getOrderId() == searchId) {
                info += "Delivery ID: " + deliveries.get(i).getDeliveryId() + "\n" +
                        "Address: " + deliveries.get(i).getDeliveryAddress() + "\n" +
                        "Delivery Status: " + deliveries.get(i).getDeliveryStatus() + "\n" +
                        "Arrival: " + deliveries.get(i).getEstimatedArrival();
                found = true;
            }
        }

        if (!found) {
            trackingOutputTA.setText("No record found!");
            statusLabel.setText("Not found.");
        } else {
            trackingOutputTA.setText(info);
            statusLabel.setText("Status loaded.");
        }
    }
    }
