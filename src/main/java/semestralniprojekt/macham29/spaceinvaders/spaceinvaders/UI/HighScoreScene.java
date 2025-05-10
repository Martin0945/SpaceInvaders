package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.Game;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.GameState;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;

import java.util.List;
import java.util.logging.Logger;

public class HighScoreScene {
    private final Scene highScoreScene;
    private final Stage stage;
    private final Game game;
    private final VBox scoreBox;
    private static final Logger logger = Logger.getLogger(HighScoreScene.class.getName());

    public HighScoreScene(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.stage = stage;

        Canvas canvas = new Canvas(ImageId.HIGHSCORE.getWidth(), ImageId.HIGHSCORE.getHeight());

        Image backgroundImage = new Image(getClass().getResourceAsStream("/" + ImageId.HIGHSCORE.getFileName()));
        BackgroundImage bgrImg = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background bg = new Background(bgrImg);

        StackPane root = new StackPane();
        root.setBackground(bg);

        Label title = new Label("High Scores");
        title.setStyle("-fx-font-size: 36px; -fx-text-fill: gold;");

        scoreBox = new VBox(5);
        scoreBox.setAlignment(Pos.CENTER);

        VBox content = new VBox(10);
        content.setAlignment(Pos.CENTER);
        content.getChildren().addAll(title, scoreBox);
        root.getChildren().add(content);

        root.getChildren().add(canvas);

        canvas.setOnMouseClicked(e -> {
            double clickX = e.getX();
            double clickY = e.getY();
            if (clickX >= 356 && clickX <= 464 && clickY >= 503 && clickY <= 557) {
                if (game.isFromWinMenu()) {
                    logger.info("Returning to win menu after pressing back button in highscore scene");
                    game.fromWinMenu();
                    game.setGameState(GameState.WON);
                } else {
                    logger.info("Returning to main menu after pressing back button in highscore scene");
                    game.setGameState(GameState.MAIN_MENU);
                }
            }
        });

        highScoreScene = new Scene(root, 800, 600);
    }

    public void show() {
        List<Double> scores = game.getHighscoreManager().loadHighScores();
        scoreBox.getChildren().clear();
        for (int i = 0; i < scores.size(); i++) {
            Label scoreLabel = new Label((i + 1) + ". " + scores.get(i));
            scoreLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");
            scoreBox.getChildren().add(scoreLabel);
        }

        stage.setScene(highScoreScene);
    }
}