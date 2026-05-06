package com.university.lms;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        URL fxmlLocation = getClass().getResource("/fxml/login.fxml");
        if (fxmlLocation == null) {
            System.err.println("Could not find FXML file!");
            return;
        }
        Parent root = FXMLLoader.load(fxmlLocation);
        primaryStage.setTitle("University Library Management System");
        primaryStage.setScene(new Scene(root, 400, 500));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
