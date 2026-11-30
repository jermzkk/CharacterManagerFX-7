package com.unpri.charactermanager;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.CharacterController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/unpri/charactermanager/view/CharacterView.fxml")
        );
        Parent root = loader.load();

        CharacterController controller = loader.getController();
        controller.setManager(new CharacterManager());

        Scene scene = new Scene(root, 900, 600);
        primaryStage.setTitle("Character Manager v0.7 — JavaFX MVC");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}