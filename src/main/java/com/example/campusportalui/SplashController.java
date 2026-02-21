package com.example.campusportalui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SplashController {

    @FXML
    private void goLogin(javafx.event.ActionEvent e) throws Exception {
        Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        scene.getStylesheets().add(getClass().getResource("css/login.css").toExternalForm());

        stage.setScene(scene);
    }
}