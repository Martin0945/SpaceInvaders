package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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

    private static final int VBOX_X_POS = 310;
    private static final int VBOX_Y_POS = 50;

    private static final int BUTTON_X_POS = 338;
    private static final int BUTTON_Y_POS = 495;

    public HighScoreScene(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.stage = stage;

        Canvas canvas = new Canvas(ImageId.HIGHSCORE.getWidth(), ImageId.HIGHSCORE.getHeight());

        Image backgroundImage = new Image(getClass().getResourceAsStream("/" + ImageId.HIGHSCORE.getFileName()));
        Image backImg = new Image(getClass().getResourceAsStream("/" + ImageId.BACK.getFileName()));

        BackgroundImage bgrImg = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background bg = new Background(bgrImg);


        Pane root = new Pane();
        root.setBackground(bg);

        Label title = new Label("High Scores");
        title.setStyle("-fx-font-size: 36px; -fx-text-fill: gold;");

        scoreBox = new VBox(5);
        scoreBox.setAlignment(Pos.CENTER);

        VBox content = new VBox(10);
        content.setAlignment(Pos.CENTER);
        content.setLayoutX(VBOX_X_POS);
        content.setLayoutY(VBOX_Y_POS);
        content.getChildren().addAll(title, scoreBox);
        root.getChildren().add(content);

        ImageView backButtonImg = new ImageView(backImg);
        Button backButton = new Button("", backButtonImg);
        backButton.setLayoutX(BUTTON_X_POS);
        backButton.setLayoutY(BUTTON_Y_POS);
        backButton.setPrefSize(ImageId.BACK.getWidth(),ImageId.BACK.getHeight());
        backButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        root.getChildren().addAll(canvas, backButton);


        backButton.setOnAction(e -> {
            if (game.isFromWinMenu()) {
                logger.info("Returning to win menu after pressing back button in highscore scene");
                game.fromWinMenu();
                game.setGameState(GameState.WON);
            } else {
                logger.info("Returning to main menu after pressing back button in highscore scene");
                game.setGameState(GameState.MAIN_MENU);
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