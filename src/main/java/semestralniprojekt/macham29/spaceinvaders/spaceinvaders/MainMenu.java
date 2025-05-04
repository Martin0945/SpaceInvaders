package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import static javafx.application.Platform.exit;


public class MainMenu {
    private final Scene mainMenuScene;
    private final Scene gameScene;
    private final Stage stage;
    private final Game game;


    public MainMenu(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.gameScene = gameScene;
        this.stage = stage;

        Canvas canvas = new Canvas(ImageId.MAINMENU.getWidth(), ImageId.MAINMENU.getHeight());
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Image mainMenuImg = new Image(getClass().getResourceAsStream("/"+ImageId.MAINMENU.getFileName()));

        gc.drawImage(mainMenuImg, 0, 0, ImageId.MAINMENU.getWidth(), ImageId.MAINMENU.getHeight());

        canvas.setOnMouseClicked(e -> {
            double clickX = e.getX();
            double clickY = e.getY();
            if(clickX >= 274 && clickX <= 525 && clickY >= 337 && clickY <= 396){
                game.start();
                stage.setScene(gameScene);
            }
            if(clickX >= 304 && clickX <= 495 && clickY >= 419 && clickY <= 472){
                game.setGameState(GameState.HIGHSCORE_TABLE);
            }
            if(clickX >= 342 && clickX <= 450 && clickY >= 491 && clickY <= 545){
                exit();
            }
        });

        Pane root = new Pane(canvas);
        mainMenuScene = new Scene(root,800,600);
    }

    public void show() {
            stage.setScene(mainMenuScene);
        }


}
