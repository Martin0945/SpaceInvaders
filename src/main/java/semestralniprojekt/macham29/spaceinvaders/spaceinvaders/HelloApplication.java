package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class HelloApplication extends Application {
    private final Image bgrImage = new Image("background.png");
    private final double bgrWidth = bgrImage.getWidth();
    private final double bgrHeight = bgrImage.getHeight();

    private final Image birdImage = new Image("bird0.png");

    private final Canvas canvas = new Canvas(bgrWidth, bgrHeight);


    @Override
    public void start(Stage stage){
        drawBackground();
        drawItems();

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root,bgrWidth, bgrHeight);
        stage.setTitle("Flappy bird!");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    private void drawBackground(){
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(bgrImage, 0, 0);
    }

    private void drawItems(){
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(birdImage, 100, 280);
    }

    public static void main(String[] args) {
        launch();
    }
}