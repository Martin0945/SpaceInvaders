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


public class WinScreen {
    private static final Logger logger = Logger.getLogger(WinScreen.class.getName());

    private final Scene winScreen;
    private final Stage stage;
    private final Game game;
    private final Canvas canvas = new Canvas(ImageId.WINSCREEN.getWidth(), ImageId.WINSCREEN.getHeight());
    private final GraphicsContext gc = canvas.getGraphicsContext2D();

    private final int PLAY_AGAIN_BUTTON_X = 222;
    private final int PLAY_AGAIN_BUTTON_Y = 320;
    private final int SHOW_HIGHSCORE_BUTTON_X = 222;
    private final int SHOW_HIGHSCORE_BUTTON_Y = 394;
    private final int EXIT_BUTTON_X = 325;
    private final int EXIT_BUTTON_Y = 474;

    private final Image winScreenImg;

    public WinScreen(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.stage = stage;

        this.winScreenImg  = new Image(getClass().getResourceAsStream("/"+ImageId.WINSCREEN.getFileName()));
        Image playAgainImg = new Image(getClass().getResourceAsStream("/"+ImageId.PLAYAGAIN.getFileName()));
        Image showHSImg = new Image(getClass().getResourceAsStream("/"+ImageId.SHOWHIGHSCORE.getFileName()));
        Image exitImg = new Image(getClass().getResourceAsStream("/"+ImageId.EXITWIN.getFileName()));

        gc.drawImage(winScreenImg, 0, 0, ImageId.WINSCREEN.getWidth(), ImageId.WINSCREEN.getHeight());

        ImageView playAgainBImg = new ImageView(playAgainImg);
        Button playAgainB = new Button("",playAgainBImg);
        playAgainB.setLayoutX(PLAY_AGAIN_BUTTON_X);
        playAgainB.setLayoutY(PLAY_AGAIN_BUTTON_Y);
        playAgainB.setPrefSize(ImageId.PLAYAGAIN.getWidth(),ImageId.PLAYAGAIN.getHeight());
        playAgainB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView showHSImgB = new ImageView(showHSImg);
        Button showHSB = new Button("",showHSImgB);
        showHSB.setLayoutX(SHOW_HIGHSCORE_BUTTON_X);
        showHSB.setLayoutY(SHOW_HIGHSCORE_BUTTON_Y);
        showHSB.setPrefSize(ImageId.HIGHSCOREBUTTON.getWidth(),ImageId.HIGHSCOREBUTTON.getHeight());
        showHSB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView exitButtonImg = new ImageView(exitImg);
        Button exitB = new Button("",exitButtonImg);
        exitB.setLayoutX(EXIT_BUTTON_X);
        exitB.setLayoutY(EXIT_BUTTON_Y);
        exitB.setPrefSize(ImageId.EXITWIN.getWidth(),ImageId.EXITWIN.getHeight());
        exitB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        playAgainB.setOnAction(e -> {
            game.start();
            stage.setScene(gameScene);
        });

        showHSB.setOnAction(e -> {
            game.fromWinMenu();
            logger.info("Opening highscore table from Victory screen");
            game.setGameState(GameState.HIGHSCORE_TABLE);
        });

        exitB.setOnAction(e -> {
            logger.info("Returning to main menu from Victory screen");
            game.setGameState(GameState.MAIN_MENU);
        });

        Pane root = new Pane(canvas, playAgainB, showHSB, exitB);
        winScreen = new Scene(root,800,600);
    }

    private void drawScore(GraphicsContext gc){
        gc.drawImage(winScreenImg, 0, 0, ImageId.WINSCREEN.getWidth(), ImageId.WINSCREEN.getHeight());
        gc.setFont(new Font("Arial", 40));
        gc.setFill(Color.LIGHTYELLOW);
        gc.fillText(String.valueOf(game.getScore()), 440, 309);
    }

    public void show() {
        drawScore(gc);
        stage.setScene(winScreen);
    }
}
