package org.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Objects;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        URL url = Objects.requireNonNull(
                Main.class.getResource("Main.fxml"),
                "Main.fxml introuvable à côté de Main.class");

        Parent root = FXMLLoader.load(url);
        stage.setTitle("Convertisseur XML / JSON / YAML");
        stage.setScene(new Scene(root, 950, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}