package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class MainMenu {
    private final Scene mainMenuScene;
    private final Scene gameScene;
    private final Stage stage;
    private final Game game;

    public MainMenu(Game game, Scene gameScene, Stage stage) {
        this.game = game;
        this.gameScene = gameScene;
        this.stage = stage;

        Button saveGameButton = new Button("Show Highscores");
        Button startGameButton = new Button("Start game");
        startGameButton.setOnAction(e -> {
            game.start();
            stage.setScene(gameScene);
        });
        VBox root = new VBox(saveGameButton, startGameButton);
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);
        mainMenuScene = new Scene(root,800,600);
    }

        public void show() {
            stage.setScene(mainMenuScene);
        }


}
