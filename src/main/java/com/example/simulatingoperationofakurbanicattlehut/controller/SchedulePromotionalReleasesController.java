package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.SeasonalPromotion;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.util.ArrayList;

public class SchedulePromotionalReleasesController {
    @javafx.fxml.FXML
    private DatePicker releaseDateDP;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> promotionCMB;
    @javafx.fxml.FXML
    private TextField ReleaseTimeTF;
    @javafx.fxml.FXML
    private ListView offersListView;

    private ArrayList<SeasonalPromotion> promoList;
    private Alert a;

    @javafx.fxml.FXML
     public void initialize(){
        promoList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);
        promoList = new ArrayList<>(FileStorageHelper.readList("data/promotions.bin"));
        promotionCMB.setItems(FXCollections.observableArrayList(promoList));
    }

    @javafx.fxml.FXML
    public void ConfirmScheduleOA(ActionEvent actionEvent) {
        if (promotionCMB.getValue() == null || releaseDateDP.getValue() == null || ReleaseTimeTF.getText().isEmpty()) {
            a.setContentText("Please fill all schedule fields!");
            a.show();
            return;
        }

        for (int i = 0; i < promoList.size(); i++) {
            if (promoList.get(i).getPromotionId() == promotionCMB.getValue().getpromotionId()) {
                promoList.get(i).setReleaseDate(releaseDateDP.getValue());
                promoList.get(i).setReleaseTime(ReleaseTimeTF.getText());
                promoList.get(i).setStatus("Scheduled");
            }
        }
        FileStorageHelper.writeList("data/promotions.bin", promoList);
        statusLabel.setText("Schedule confirmed!");
    }
    }
