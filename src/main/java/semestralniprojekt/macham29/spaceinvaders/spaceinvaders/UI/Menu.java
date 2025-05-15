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

public class Menu {
    private static final Logger logger = Logger.getLogger(Menu.class.getName());

    private final Scene menuScene;
    private final Stage stage;

    private static final int RESET_BUTTON_X = 260;
    private static final int RESET_BUTTON_Y = 325;
    private static final int RESUME_BUTTON_X = 290;
    private static final int RESUME_BUTTON_Y = 405;
    private static final int EXIT_BUTTON_X = 335;
    private static final int EXIT_BUTTON_Y = 480;
    private static final int SAVE_BUTTON_X = 670;
    private static final int SAVE_BUTTON_Y = 520;

    public Menu(Game game, Scene gameScene, Stage stage) {
        this.stage = stage;

        Canvas canvas = new Canvas(ImageId.MENU.getWidth(), ImageId.MENU.getHeight());
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Image menuImg = new Image(getClass().getResourceAsStream("/"+ImageId.MENU.getFileName()));
        Image resetImg = new Image(getClass().getResourceAsStream("/"+ImageId.RESET.getFileName()));
        Image resumeImg = new Image(getClass().getResourceAsStream("/"+ImageId.RESUME.getFileName()));
        Image exitImg = new Image(getClass().getResourceAsStream("/"+ImageId.EXIT.getFileName()));
        Image saveImg = new Image(getClass().getResourceAsStream("/"+ImageId.SAVE.getFileName()));


        gc.drawImage(menuImg, 0, 0, ImageId.MENU.getWidth(), ImageId.MENU.getHeight());

        ImageView resetButtonImg = new ImageView(resetImg);
        Button resetB = new Button("",resetButtonImg);
        resetB.setLayoutX(RESET_BUTTON_X);
        resetB.setLayoutY(RESET_BUTTON_Y);
        resetB.setPrefSize(ImageId.RESET.getWidth(),ImageId.RESET.getHeight());
        resetB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView resumeButtonImg = new ImageView(resumeImg);
        Button resumeB = new Button("",resumeButtonImg);
        resumeB.setLayoutX(RESUME_BUTTON_X);
        resumeB.setLayoutY(RESUME_BUTTON_Y);
        resumeB.setPrefSize(ImageId.RESUME.getWidth(),ImageId.RESUME.getHeight());
        resumeB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView exitButtonImg = new ImageView(exitImg);
        Button exitB = new Button("",exitButtonImg);
        exitB.setLayoutX(EXIT_BUTTON_X);
        exitB.setLayoutY(EXIT_BUTTON_Y);
        exitB.setPrefSize(ImageId.EXIT.getWidth(),ImageId.EXIT.getHeight());
        exitB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        ImageView saveButtonImg = new ImageView(saveImg);
        Button saveB = new Button("",saveButtonImg);
        saveB.setLayoutX(SAVE_BUTTON_X);
        saveB.setLayoutY(SAVE_BUTTON_Y);
        saveB.setPrefSize(ImageId.SAVE.getWidth(),ImageId.SAVE.getHeight());
        saveB.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        resetB.setOnAction(e -> {
            game.start();
            stage.setScene(gameScene);
        });

        resumeB.setOnAction(e -> {
            logger.info("Resuming game");
            game.setGameState(GameState.PLAYING);
            stage.setScene(gameScene);
        });

        exitB.setOnAction(e -> {
            logger.info("Returning to main menu from menu");
            game.setGameState(GameState.MAIN_MENU);
        });

        saveB.setOnAction(e -> {
            logger.info("Saving game data");
            game.saveGameData("data/savedGame.json");
        });

        Pane root = new Pane(canvas, resetB, resumeB, exitB, saveB);
        menuScene = new Scene(root,800,600);
    }

    public void show() {
        stage.setScene(menuScene);
    }


}
