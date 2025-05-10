package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.Game;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.GameState;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;

import java.util.logging.Logger;


import static javafx.application.Platform.exit;


public class WinScreen {
    private static final Logger logger = Logger.getLogger(WinScreen.class.getName());

    private final Scene winScreen;
    private final Stage stage;
    private final Game game;
    private final Canvas canvas = new Canvas(ImageId.WINSCREEN.getWidth(), ImageId.WINSCREEN.getHeight());
    private final GraphicsContext gc = canvas.getGraphicsContext2D();


    public WinScreen(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.stage = stage;

        Image mainMenuImg = new Image(getClass().getResourceAsStream("/"+ImageId.WINSCREEN.getFileName()));

        gc.drawImage(mainMenuImg, 0, 0, ImageId.WINSCREEN.getWidth(), ImageId.WINSCREEN.getHeight());

        Pane root = new Pane(canvas);

        canvas.setOnMouseClicked(e -> {
            double clickX = e.getX();
            double clickY = e.getY();
            if(clickX >= 196 && clickX <= 537 && clickY >= 328 && clickY <= 385){
                game.start();
                stage.setScene(gameScene);
            }

            if(clickX >= 196 && clickX <= 537 && clickY >= 402 && clickY <= 458){
                game.fromWinMenu();
                logger.info("Opening highscore table from Victory screen");
                game.setGameState(GameState.HIGHSCORE_TABLE);
            }

            if(clickX >= 334 && clickX <= 438 && clickY >= 480 && clickY <= 532){
                logger.info("Exiting game after pressing exit in Victory screen");
                exit();
            }
        });

        winScreen = new Scene(root,800,600);
    }

    private void drawScore(GraphicsContext gc){
        gc.setFont(new Font("Arial", 40));
        gc.setFill(Color.LIGHTYELLOW);
        gc.fillText(String.valueOf(game.getScore()), 440, 309);
    }

    public void show() {
        drawScore(gc);
        stage.setScene(winScreen);
    }
}
