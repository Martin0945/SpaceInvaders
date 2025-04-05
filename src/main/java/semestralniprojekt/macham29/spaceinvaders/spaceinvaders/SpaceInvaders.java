package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class SpaceInvaders extends Application {

    @Override
    public void start(Stage stage){

        StackPane root = new StackPane();
        Scene scene = new Scene(root,480,640);
        stage.setTitle("Space Invaders");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}