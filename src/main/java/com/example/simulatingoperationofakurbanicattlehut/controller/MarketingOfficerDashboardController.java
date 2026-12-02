package com.example.simulatingoperationofakurbanicattlehut.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class MarketingOfficerDashboardController {
    @javafx.fxml.FXML
    private Button OpenOrganizeMediaAssetsOA;
    @javafx.fxml.FXML
    private Button OpenAnalyzePromotionEngagementOA;
    @javafx.fxml.FXML
    private Button OpenPublishPublicNoticesOA;
    @javafx.fxml.FXML
    private Button OpenConfigureSpecialOffersOA;
    @javafx.fxml.FXML
    private Button OpenCompileMarketingReportsOA;
    @javafx.fxml.FXML
    private Button OpenCurateFeaturedHighlightsOA;
    @javafx.fxml.FXML
    private Button HandleLogoutOA;
    @javafx.fxml.FXML
    private Button OpenSchedulePromotionalReleasesOA;
    @javafx.fxml.FXML
    private Button OpenPlanSeasonalPromotionsOA;

    private Alert a;

    @javafx.fxml.FXML
    public void initialize() {
        a = new Alert(Alert.AlertType.ERROR);

        OpenPlanSeasonalPromotionsOA.setOnAction(e -> loadPage("PlanSeasonalPromotions.fxml"));
        OpenPublishPublicNoticesOA.setOnAction(e -> loadPage("PublishPublicNotices.fxml"));
        OpenCurateFeaturedHighlightsOA.setOnAction(e -> loadPage("CurateFeaturedHighlights.fxml"));
        OpenSchedulePromotionalReleasesOA.setOnAction(e -> loadPage("SchedulePromotionalReleases.fxml"));
        OpenConfigureSpecialOffersOA.setOnAction(e -> loadPage("ConfigureSpecialOffers.fxml"));
        OpenOrganizeMediaAssetsOA.setOnAction(e -> loadPage("OrganizeMediaAssets.fxml"));
        OpenAnalyzePromotionEngagementOA.setOnAction(e -> loadPage("AnalyzePromotionEngagement.fxml"));
        OpenCompileMarketingReportsOA.setOnAction(e -> loadPage("CompileMarketingReports.fxml"));

        HandleLogoutOA.setOnAction(e -> {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/com/example/simulatingoperationofakurbanicattlehut/view/DigitalShopperDashboard.fxml"));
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
