package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import static javafx.application.Platform.exit;


public class SpaceInvadersUI extends Application {


    @Override
    public void start(Stage stage) {
        final double bgrWidth = ImageId.BACKGROUND.getWidth();
        final double bgrHeight = ImageId.BACKGROUND.getHeight();

        Player player = new Player(bgrWidth/2,550);


        Canvas canvas = new Canvas(bgrWidth, bgrHeight);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Image bgrImage = new Image(getClass().getResourceAsStream("/"+ImageId.BACKGROUND.getFileName()));
        Image playerImage = new Image(getClass().getResourceAsStream("/"+ImageId.PLAYER.getFileName()));

        AnimationTimer timer = new AnimationTimer() {
            public void handle(long now) {
                gc.clearRect(0, 0, bgrWidth, bgrHeight);
                gc.drawImage(bgrImage, 0, 0, bgrWidth, bgrHeight);
                gc.drawImage(playerImage, player.getX(), player.getY(), ImageId.PLAYER.getWidth(), ImageId.PLAYER.getHeight());
            }
        };

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);

        scene.addEventHandler(KeyEvent.KEY_PRESSED, event ->{
            if(event.getCode() == KeyCode.A){
                player.moveLeft();
            }
            if(event.getCode() == KeyCode.D){
                player.moveRight();
            }
            if(event.getCode() == KeyCode.ESCAPE){
                System.out.println("Exiting game after pressing ESCAPE");
                exit();
            }
        });

        stage.setTitle("Space Invaders");
        stage.setResizable(false);
        stage.setScene(scene);
        timer.start();
        stage.show();



    }



    public static void main(String[] args) {
        launch();
    }
}