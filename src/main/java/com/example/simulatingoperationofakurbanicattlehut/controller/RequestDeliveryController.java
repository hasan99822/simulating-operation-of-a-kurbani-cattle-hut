package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DeliveryRequest;
import com.example.simulatingoperationofakurbanicattlehut.model.Order;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.util.ArrayList;

public class RequestDeliveryController {
    @javafx.fxml.FXML
    private ComboBox<String> preferredTimeCMB;
    @javafx.fxml.FXML
    private Text addressTA;
    @javafx.fxml.FXML
    private TextField OrderIdTF;
    @javafx.fxml.FXML
    private TextArea addressTableArea;
    @javafx.fxml.FXML
    private Label statusLabel;

    private ArrayList<DeliveryRequest> deliveryList;
    private Alert a;

    @javafx.fxml.FXML
     public void initialize(){
        deliveryList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        deliveryList = new ArrayList<>(FileStorageHelper.readList("data/deliveries.bin"));
        preferredTimeCMB.getItems().addAll("Morning (8 AM - 12 PM)", "Afternoon (1 PM - 5 PM)", "Night (7 PM - 11 PM)");
    }

    @javafx.fxml.FXML
    public void SubmitRequestOA(ActionEvent actionEvent) {
        if (orderIdTF.getText().isEmpty() || addressTA.getText().isEmpty() || preferredTimeCMB.getValue() == null) {
            a.setContentText("Please fill all delivery fields!");
            a.show();
            return;
        }

        int ordId = Integer.parseInt(OrderIdTF.getText());
        ArrayList<Order> orders = new ArrayList<>(FileStorageHelper.readList("data/orders.bin"));
        boolean valid = false;
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderId() == ordId) {
                valid = true;
                break;
            }
        }

        if (!valid) {
            a.setContentText("Order ID not found!");
            a.show();
            return;
        }

        int delId = 300 + deliveryList.size() + 1;
        DeliveryRequest obj1 = new DeliveryRequest(
                delId,
                ordId,
                addressTA.getText(),
                preferredTimeCMB.getValue(),
                "Scheduled",
                "Within 24 Hours"
        );
        deliveryList.add(obj1);
        FileStorageHelper.writeList("data/deliveries.bin", deliveryList);

        statusLabel.setText("Delivery Requested! ID: " + delId);
    }
    }
}
