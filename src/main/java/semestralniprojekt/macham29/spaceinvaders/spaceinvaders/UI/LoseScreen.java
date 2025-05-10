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
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;

import java.util.logging.Logger;


import static javafx.application.Platform.exit;


public class LoseScreen {
    private static final Logger logger = Logger.getLogger(LoseScreen.class.getName());

    private final Scene loseScreen;
    private final Stage stage;
    private final Game game;

    private final Canvas canvas = new Canvas(ImageId.LOSESCREEN.getWidth(), ImageId.LOSESCREEN.getHeight());
    private final GraphicsContext gc = canvas.getGraphicsContext2D();


    public LoseScreen(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.stage = stage;

        Image mainMenuImg = new Image(getClass().getResourceAsStream("/"+ImageId.LOSESCREEN.getFileName()));

        gc.drawImage(mainMenuImg, 0, 0, ImageId.LOSESCREEN.getWidth(), ImageId.LOSESCREEN.getHeight());

        Pane root = new Pane(canvas);

        canvas.setOnMouseClicked(e -> {
            double clickX = e.getX();
            double clickY = e.getY();
            if(clickX >= 236 && clickX <= 562 && clickY >= 350 && clickY <= 441){
                game.start();
                stage.setScene(gameScene);
            }

            if(clickX >= 236 && clickX <= 562 && clickY >= 469 && clickY <= 554){
                logger.info("Exiting game after pressing exit in Lose screen");
                exit();
            }
        });

        loseScreen = new Scene(root,800,600);
    }

    private void drawScore(GraphicsContext gc){
        gc.setFont(new Font("Arial", 40));
        gc.setFill(Color.LIGHTYELLOW);
        gc.fillText(String.valueOf(game.getScore()), 475, 309);
    }

    public void show() {
        drawScore(gc);
        stage.setScene(loseScreen);
    }


}
