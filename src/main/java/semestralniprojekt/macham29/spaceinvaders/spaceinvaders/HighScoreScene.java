package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

public class HighScoreScene {
    private final Scene highScoreScene;
    private final Stage stage;
    private final Game game;
    private final VBox scoreBox;

    public HighScoreScene(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.stage = stage;

        Image backgroundImage = new Image(getClass().getResourceAsStream("/" + ImageId.BACKGROUND.getFileName()));
        BackgroundImage bgrImg = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
        Background bg = new Background(bgrImg);

        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);
        root.setBackground(bg);

        Label title = new Label("High Scores");
        title.setStyle("-fx-font-size: 36px; -fx-text-fill: gold;");

        scoreBox = new VBox(5);
        scoreBox.setAlignment(Pos.CENTER);

        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            if (game.isFromWinMenu()) {
                game.fromWinMenu();
                game.setGameState(GameState.WON);
            } else {
                game.setGameState(GameState.MAIN_MENU);
            }
        });

        root.getChildren().addAll(title, scoreBox, backButton);
        highScoreScene = new Scene(root, 800, 600);
    }

    public void show() {
        List<Integer> scores = game.getHighscoreManager().loadHighScores();
        scoreBox.getChildren().clear(); // smaž staré
        for (int i = 0; i < scores.size(); i++) {
            Label scoreLabel = new Label((i + 1) + ". " + scores.get(i));
            scoreLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");
            scoreBox.getChildren().add(scoreLabel);
        }

        stage.setScene(highScoreScene);
    }
}

