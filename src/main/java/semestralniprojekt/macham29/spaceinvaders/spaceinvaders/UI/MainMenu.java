package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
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


    public MainMenu(Game game, Scene gameScene, Stage stage) {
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
                logger.info("Opening highscore table from main menu");
                game.setGameState(GameState.HIGHSCORE_TABLE);
            }
            if(clickX >= 342 && clickX <= 450 && clickY >= 491 && clickY <= 545){
                logger.info("Exiting game after pressing exit in main menu");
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
