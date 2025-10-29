/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 *
 * @author munoz
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Ajusta el nombre del archivo EXACTO: Main.fxml o primary.fxml
        var url = getClass().getResource("/com/una/githubclient/primary.fxml");
        if (url == null) throw new IllegalStateException("FXML no encontrado en /com/una/githubclient/primary.fxml");

        Pane root = FXMLLoader.load(url);
        stage.setTitle("GitHub Client — base");
        stage.setScene(new Scene(root, 600, 400));
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}

