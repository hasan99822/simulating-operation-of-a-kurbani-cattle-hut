package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.util.ArrayList;

public class BuyerRegistrationController {

    @javafx.fxml.FXML
    private TextField FullNameTF;
    @javafx.fxml.FXML
    private Label StatusLabel;
    @javafx.fxml.FXML
    private PasswordField PasswordPF;
    @javafx.fxml.FXML
    private TextField PhoneNumberTF;
    @javafx.fxml.FXML
    private TextField EmailTF;
    @javafx.fxml.FXML
    private PasswordField ConfirmPasswordPF;

    ArrayList<DigitalShopper> DigitalShopper;
    Alert a;
    ArrayList<MarketingOfficer> list = new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));

    @javafx.fxml.FXML
    public void initialize() {
        list = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        list = FileStorageHelper.readList("data/buyers.bin");
    }

    @javafx.fxml.FXML
    public void registerOA(ActionEvent actionEvent) {

        if (FullNameTF.getText().isEmpty() && PhoneNumberTF.getText().isEmpty() && EmailTF.getText().isEmpty() && PasswordPF.getText().isEmpty()) {
            a.setContentText("Please fill all fields!");
            a.show();
            return;
        }
        if (!PasswordPF.getText().equals(ConfirmPasswordPF.getText())) {
            a.setContentText("Passwords do not match!");
            a.show();
            return;
        }

        int buyerId = 1000 + list.size() + 1;
        DigitalShopper obj1 = new DigitalShopper(
                buyerId,
                FullNameTF.getText(),
                PhoneNumberTF.getText(),
                EmailTF.getText(),
                PasswordPF.getText()
        );
        list.add(obj1);
        FileStorageHelper.writeList("data/buyers.bin", list);

        StatusLabel.setText("Registration Done! ID: " + buyerId);
    }
}