package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.Game;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.GameState;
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

    private final int EXIT_BUTTON_X = 225;
    private final int EXIT_BUTTON_Y = 455;
    private final int TRY_AGAIN_BUTTON_X = 225;
    private final int TRY_AGAIN_BUTTON_Y = 335;

    Image mainMenuImg;

    public LoseScreen(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.stage = stage;

        this.mainMenuImg = new Image(getClass().getResourceAsStream("/"+ImageId.LOSESCREEN.getFileName()));
        Image exitImg = new Image(getClass().getResourceAsStream("/"+ImageId.EXITLOSE.getFileName()));
        Image tryAgainImg = new Image(getClass().getResourceAsStream("/"+ImageId.TRYAGAIN.getFileName()));


        gc.drawImage(mainMenuImg, 0, 0, ImageId.LOSESCREEN.getWidth(), ImageId.LOSESCREEN.getHeight());

        ImageView exitButtonImg = new ImageView(exitImg);
        Button exitB = new Button("",exitButtonImg);
        exitB.setLayoutX(EXIT_BUTTON_X);
        exitB.setLayoutY(EXIT_BUTTON_Y);
        exitB.setPrefSize(ImageId.EXITLOSE.getWidth(),ImageId.EXITLOSE.getHeight());
        exitB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView tryAgainButtonImg = new ImageView(tryAgainImg);
        Button tryAgainB = new Button("",tryAgainButtonImg);
        tryAgainB.setLayoutX(TRY_AGAIN_BUTTON_X);
        tryAgainB.setLayoutY(TRY_AGAIN_BUTTON_Y);
        tryAgainB.setPrefSize(ImageId.TRYAGAIN.getWidth(),ImageId.TRYAGAIN.getHeight());
        tryAgainB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        exitB.setOnAction(e -> {
            logger.info("Returning to main menu from lose screen");
            game.setGameState(GameState.MAIN_MENU);
        });

        tryAgainB.setOnAction(e -> {
            game.start();
            stage.setScene(gameScene);
        });

        Pane root = new Pane(canvas, exitB, tryAgainB);
        loseScreen = new Scene(root,800,600);
    }

    private void drawScore(GraphicsContext gc){
        gc.drawImage(mainMenuImg, 0, 0, ImageId.LOSESCREEN.getWidth(), ImageId.LOSESCREEN.getHeight());
        gc.setFont(new Font("Arial", 40));
        gc.setFill(Color.LIGHTYELLOW);
        gc.fillText(String.valueOf(game.getScore()), 475, 309);
    }

    public void show() {
        drawScore(gc);
        stage.setScene(loseScreen);
    }


}
