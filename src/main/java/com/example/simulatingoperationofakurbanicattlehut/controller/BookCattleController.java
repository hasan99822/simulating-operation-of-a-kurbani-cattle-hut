package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.Booking;
import com.example.simulatingoperationofakurbanicattlehut.model.Cattle;
import com.example.simulatingoperationofakurbanicattlehut.model.DigitalShopper;
import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookCattleController {
    @javafx.fxml.FXML
    private ComboBox<DigitalShopper> timeSlotCMB;
    @javafx.fxml.FXML
    private TextField BuyerIdTF;
    @javafx.fxml.FXML
    private DatePicker visitDatePicker;
    @javafx.fxml.FXML
    private Text visitDateDP;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private ComboBox<DigitalShopper> cattleCMB;

    ArrayList<DigitalShopper> DigitalShopper;
    Alert a;
    ArrayList<MarketingOfficer> list = new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));

    @javafx.fxml.FXML
    public void initialize() {
        list = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        list = FileStorageHelper.readList("data/buyers.bin");
        List<Cattle> allCattle = FileStorageHelper.readList("data/cattle.bin");
        List<Cattle> availableList = new ArrayList<>();
        for (int i = 0; i < allCattle.size(); i++) {
            if (allCattle.get(i).getAvailabilityStatus().equals("Available")) {
                availableList.add(allCattle.get(i));
            }
        }
        cattleCMB.setItems(FXCollections.observableArrayList(availableList));
        timeSlotCMB.getItems().addAll("09:00 AM - 11:00 AM", "03:00 PM - 05:00 PM", "07:00 PM - 09:00 PM");
    }

    @javafx.fxml.FXML
    public void ConfirmBookingOA(ActionEvent actionEvent) {

        if (BuyerIdTF.getText().isEmpty() && cattleCMB.getValue() == null && visitDatePicker.getValue() == null && timeSlotCMB.getValue() == null) {
            a.setContentText("Please fill up all fields!");
            a.show();
            return;
        }

        int bId = 500 + list.size() + 1;
        int buyerId = Integer.parseInt(BuyerIdTF.getText());
        Booking obj1 = new Booking(
                bId,
                buyerId,
                cattleCMB.getValue().getCattleId(),
                visitDatePicker.getValue(),
                timeSlotCMB.getValue(),
                "Reserved"
        );
        list.add(obj1);
        FileStorageHelper.writeList("data/bookings.bin", list);

        List<Cattle> allCattle = FileStorageHelper.readList("data/cattle.bin");
        for (int i = 0; i < allCattle.size(); i++) {
            if (allCattle.get(i).getCattleId() == cattleCMB.getValue().getCattleId()) {
                allCattle.get(i).setAvailabilityStatus("Reserved");
            }
        }
        statusLabel.setText("Booking Confirmed! ID: " + bId);
    }
}
