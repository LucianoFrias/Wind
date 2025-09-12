package org.wind.wind.controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.wind.wind.WindApplication;

import java.io.IOException;

public class MainViewController {

    @FXML
    private Button exitButton;

    @FXML
    private void openBuildPCWindow() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(WindApplication.class.getResource("fxml/buildpc-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 1024, 768);

            Stage stage = new Stage(); // 👈 crea nueva ventana
            stage.setTitle("Build a PC");
            stage.setScene(scene);

            stage.getIcons().add(new Image(WindApplication.class.getResourceAsStream("images/wind-logo.png")));

            stage.show(); // 👈 abre la nueva ventana
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void closeWindow() {
        Platform.exit();
    }

}
