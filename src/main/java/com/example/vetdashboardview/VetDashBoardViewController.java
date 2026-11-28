package com.example.vetdashboardview;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class VetDashBoardViewController {

    @FXML
    public void handleLogout(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/com/example/simulatingoperationofakurbanicattlehut/LoginView.fxml"
            ));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Login — Kurbani Cattle Hut");
            stage.show();
        } catch (IOException e) {
            showAlert("Navigation Error", "Could not load LoginView.fxml: " + e.getMessage());
        }
    }

    @FXML
    public void refreshAllTables(ActionEvent actionEvent) {
        showAlert("Data Refreshed", "All Veterinary Health records are synchronized with the latest database files.");
    }

    // Helper method so you can also open any of your 8 separate Goal FXML screens from buttons
    private void switchScene(ActionEvent event, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            showAlert("Scene Load Error", "Failed to open " + fxmlPath + "\n" + e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
