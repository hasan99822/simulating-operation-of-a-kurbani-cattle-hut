package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.model.PublicNotice;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import com.sun.javafx.charts.Legend;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;

public class PublishPublicNoticesController {
    @javafx.fxml.FXML
    private ComboBox< String> categoryCMB;
    @javafx.fxml.FXML
    private TextArea NoticeDetailsTA;
    @javafx.fxml.FXML
    private ListView noticesListView;
    @javafx.fxml.FXML
    private TextField NoticeTitleTF;
    @javafx.fxml.FXML
    private Label statusLabel;
    private ArrayList<PublicNotice> noticeList;
    private Alert a;

    @javafx.fxml.FXML
     public void initialize(){
        noticeList = new ArrayList<>();
        a = new Alert(Alert.AlertType.ERROR);

        categoryCMB.getItems().addAll("General", "Hut Timing", "Health & Safety", "Eid Delivery");
        noticeList = new ArrayList<>(FileStorageHelper.readList("data/notices.bin"));
        noticesListView.setItems(FXCollections.observableArrayList(noticeList));
    }



    @javafx.fxml.FXML
    public void PublishNoticeOA(ActionEvent actionEvent) {
        Alert a;
        if (categoryCMB.getValue() == null || NoticeTitleTF.getText().isEmpty() || NoticeDetailsTA.getText().isEmpty()) {
            a.setContentText("Please fill all notice fields!");
            a.show();
            return;
        }

        List<?> noticeList;
        int id = 10 + noticeList.size() + 1;
        PublicNotice obj1 = new PublicNotice(
                id,
                categoryCMB.getValue(),
                NoticeTitleTF.getText(),
                NoticeDetailsTA.getText(),
                false,
                0,
                "Published"
        );

        noticeList.add(obj1);
        FileStorageHelper.writeList("data/notices.bin", noticeList);
        ListView<?> noticesListView;
        noticesListView.setItems(FXCollections.observableArrayList(noticeList));
        noticesListView.setItems(FXCollections.observableArrayList(noticeList));
        statusLabel.setText("Published Notice: " + id);
    }
    }
}
