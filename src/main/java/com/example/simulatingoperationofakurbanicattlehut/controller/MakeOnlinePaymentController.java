package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.Order;
import com.example.simulatingoperationofakurbanicattlehut.model.Payment;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class MakeOnlinePaymentController {
    @javafx.fxml.FXML
    private TextField accountNumberTF;
    @javafx.fxml.FXML
    private ComboBox<DigitalShopper> paymentMethodCMB;
    @javafx.fxml.FXML
    private TextArea receiptTA;
    @javafx.fxml.FXML
    private TextField OrderIdTF;
    @javafx.fxml.FXML
    private TextField amountTF;
    @javafx.fxml.FXML
    private Label statusLabel;

    private ArrayList<Payment> paymentList;
    private Alert a;
    @javafx.fxml.FXML
    public void initialize(){
        paymentList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        paymentList = new ArrayList<>(FileStorageHelper.readList("data/payments.bin"));
        paymentMethodCMB.getItems().addAll("bKash", "Nagad", "Rocket", "Bank");
    }
    @javafx.fxml.FXML
    public void payNowOA(ActionEvent actionEvent) {
        Alert a;
        if (!OrderIdTF.getText().isEmpty() && paymentMethodCMB.getValue() != null && !accountNumberTF.getText().isEmpty() && !amountTF.getText().isEmpty()) {
            int ordId = Integer.parseInt(OrderIdTF.getText());
            ArrayList<Order> orders = new ArrayList<>(FileStorageHelper.readList("data/orders.bin"));
            Order targetOrder = null;
            for (int i = 0; i < orders.size(); i++) {
                if (orders.get(i).getOrderId() == ordId) {
                    targetOrder = orders.get(i);
                    break;
                }
            }

            if (targetOrder == null) {
                a.setContentText("Invalid Order ID!");
                a.show();
                return;
            }

            targetOrder.setPaymentStatus("Paid");
            targetOrder.setOrderStatus("Confirmed");
            FileStorageHelper.writeList("data/orders.bin", orders);

            int payId = 8000 + paymentList.size() + 1;
            Payment obj1 = new Payment(
                    payId,
                    ordId,
                    paymentMethodCMB.getValue(),
                    accountNumberTF.getText(),
                    Double.parseDouble(amountTF.getText()),
                    "Success",
                    LocalDateTime.now()
            );
            paymentList.add(obj1);
            FileStorageHelper.writeList("data/payments.bin", paymentList);

            receiptTA.setText(
                    "Payment Receipt\n" +
                            "Transaction ID: " + payId + "\n" +
                            "Order ID: " + ordId + "\n" +
                            "Method: " + paymentMethodCMB.getValue() + "\n" +
                            "Amount: " + amountTF.getText() + " BDT\n" +
                            "Status: Confirmed"
            );
            StatusLabel.setText("Payment Successful!");
        } else {
            a.setContentText("Please fill all payment fields!");
            a.show();
            return;
        }

    }

