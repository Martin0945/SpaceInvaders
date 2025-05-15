package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.Game;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.GameState;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;

import java.util.logging.Logger;

import static javafx.application.Platform.exit;


public class MainMenu {
    private final Scene mainMenuScene;
    private final Stage stage;
    private static final Logger logger = Logger.getLogger(MainMenu.class.getName());

    private static final int START_GAME_BUTTON_X = 260;
    private static final int START_GAME_BUTTON_Y = 327;
    private static final int HIGHSCORE_BUTTON_X = 292;
    private static final int HIGHSCORE_BUTTON_Y = 410;
    private static final int EXIT_BUTTON_X = 333;
    private static final int EXIT_BUTTON_Y = 481;
    private static final int LOAD_BUTTON_X = 670;
    private static final int LOAD_BUTTON_Y = 520;

    public MainMenu(Game game, Scene gameScene, Stage stage) {
        this.stage = stage;


        Canvas canvas = new Canvas(ImageId.MAINMENU.getWidth(), ImageId.MAINMENU.getHeight());
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Image mainMenuImg = new Image(getClass().getResourceAsStream("/"+ImageId.MAINMENU.getFileName()));
        Image startGameImg = new Image(getClass().getResourceAsStream("/"+ImageId.STARTGAME.getFileName()));
        Image highscoreImg = new Image(getClass().getResourceAsStream("/"+ImageId.HIGHSCOREBUTTON.getFileName()));
        Image exitImg = new Image(getClass().getResourceAsStream("/"+ImageId.EXIT.getFileName()));
        Image loadImg = new Image(getClass().getResourceAsStream("/"+ImageId.LOAD.getFileName()));

        ImageView startGameButtonImg = new ImageView(startGameImg);
        Button startGameB = new Button("",startGameButtonImg);
        startGameB.setLayoutX(START_GAME_BUTTON_X);
        startGameB.setLayoutY(START_GAME_BUTTON_Y);
        startGameB.setPrefSize(ImageId.STARTGAME.getWidth(),ImageId.STARTGAME.getHeight());
        startGameB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView highscoreButtonImg = new ImageView(highscoreImg);
        Button highscoreB = new Button("",highscoreButtonImg);
        highscoreB.setLayoutX(HIGHSCORE_BUTTON_X);
        highscoreB.setLayoutY(HIGHSCORE_BUTTON_Y);
        highscoreB.setPrefSize(ImageId.HIGHSCOREBUTTON.getWidth(),ImageId.HIGHSCOREBUTTON.getHeight());
        highscoreB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView exitButtonImg = new ImageView(exitImg);
        Button exitB = new Button("",exitButtonImg);
        exitB.setLayoutX(EXIT_BUTTON_X);
        exitB.setLayoutY(EXIT_BUTTON_Y);
        exitB.setPrefSize(ImageId.EXIT.getWidth(),ImageId.EXIT.getHeight());
        exitB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView loadButtonImg = new ImageView(loadImg);
        Button loadB = new Button("",loadButtonImg);
        loadB.setLayoutX(LOAD_BUTTON_X);
        loadB.setLayoutY(LOAD_BUTTON_Y);
        loadB.setPrefSize(ImageId.LOAD.getWidth(),ImageId.LOAD.getHeight());
        loadB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        gc.drawImage(mainMenuImg, 0, 0, ImageId.MAINMENU.getWidth(), ImageId.MAINMENU.getHeight());

        startGameB.setOnAction(e -> {
            game.start();
            stage.setScene(gameScene);
        });
        highscoreB.setOnAction(e -> {
            logger.info("Opening highscore table from main menu");
            game.setGameState(GameState.HIGHSCORE_TABLE);
        });
        exitB.setOnAction(e -> {
            logger.info("Exiting game after pressing exit in main menu");
            exit();
        });

        loadB.setOnAction(e -> {
            logger.info("Loading game data from main menu");
            game.loadGameData("data/savedGame.json");
            game.setGameState(GameState.PLAYING);
            stage.setScene(gameScene);
        });

        Pane root = new Pane(canvas, startGameB, highscoreB, exitB, loadB);
        mainMenuScene = new Scene(root,800,600);
    }

    public void show() {
            stage.setScene(mainMenuScene);
        }

}
