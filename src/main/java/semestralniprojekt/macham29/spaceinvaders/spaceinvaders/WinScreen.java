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
import java.util.logging.Logger;


import static javafx.application.Platform.exit;


public class WinScreen {
    private static final Logger logger = Logger.getLogger(Game.class.getName());

    private final Scene mainMenuScene;
    private final Scene gameScene;
    private final Stage stage;
    private final Game game;

    public WinScreen(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.gameScene = gameScene;
        this.stage = stage;

        Canvas canvas = new Canvas(ImageId.WINSCREEN.getWidth(), ImageId.WINSCREEN.getHeight());
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Image mainMenuImg = new Image(getClass().getResourceAsStream("/"+ImageId.WINSCREEN.getFileName()));

        gc.drawImage(mainMenuImg, 0, 0, ImageId.WINSCREEN.getWidth(), ImageId.WINSCREEN.getHeight());

        canvas.setOnMouseClicked(e -> {
            double clickX = e.getX();
            double clickY = e.getY();
            if(clickX >= 274 && clickX <= 525 && clickY >= 337 && clickY <= 396){
                game.start();
                stage.setScene(gameScene);
                game.setGameState(GameState.LEVEL_PAUSE);
            }
            if(clickX >= 304 && clickX <= 495 && clickY >= 419 && clickY <= 472){
                game.setGameState(GameState.PLAYING);
                stage.setScene(gameScene);
            }

            if(clickX >= 347 && clickX <= 455 && clickY >= 490 && clickY <= 545){
                logger.info("Exiting game after pressing exit in menu");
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
