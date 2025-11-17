package com.app.crypto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        // Load the FXML file to create the UI
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Selection.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 533, 378);
        stage.setTitle("Cryptography Tool");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
