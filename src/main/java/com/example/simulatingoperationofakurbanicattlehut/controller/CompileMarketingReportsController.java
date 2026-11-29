package com.example.simulatingoperationofakurbanicattlehut.controller;

import com.example.simulatingoperationofakurbanicattlehut.model.MarketingOfficer;
import com.example.simulatingoperationofakurbanicattlehut.util.FileStorageHelper;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.time.LocalDate;
import java.util.ArrayList;

public class CompileMarketingReportsController {
    @javafx.fxml.FXML
    private TextArea reportTextArea;
    @javafx.fxml.FXML
    private Label statusLabel;

    @javafx.fxml.FXML
    public void GenerateReportOA(ActionEvent actionEvent) {
            ArrayList<MarketingOfficer> list= new ArrayList<>(FileStorageHelper.readList("data/offers.bin"));


            int totalViews = 0;
            int totalClicks = 0;
        int i = 0;
        while (i < list.size()) {
            totalViews += list.get(i).getText();
            totalClicks = totalClicks + list.get(i).getText();
            i++;
        }

        String report = "Kurbani Cattle Hut - Marketing Report\n" +
                    "Date: " + LocalDate.now() + "\n" +
                    "------------------------------------\n" +
                    "Total Promotions: " + list.size() + "\n" +
                    "Total Notices: " + list.size() + "\n" +
                    "Active Offers: " + list.size() + "\n" +
                    "Total Offer Views: " + totalViews + "\n" +
                    "Total Offer Clicks: " + totalClicks + "\n" +
                    "Total Cattle Orders: " + list.size();

            reportTextArea.setText(report);
            statusLabel.setText("Report generated.");
        }
    }
