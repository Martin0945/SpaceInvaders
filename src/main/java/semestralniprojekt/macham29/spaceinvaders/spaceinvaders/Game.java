package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Projectile> projectiles = new ArrayList<>();
    private double score = 0;
    private GameState gameState = GameState.PLAYING;

    Player player = new Player(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2,550);


    public void addScore(double points) {
        score += points;
    }

    public double getScore() {
        return score;
    }

    public void start() {
    }

    public void update() {
    }

    public void loadLevel(String fileName) {
    }

    /*
    public Level getCurrentLevel() {
        return levels.get(currentLevelIndex);
    }

     */

    public Player getPlayer() { return player; }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }
}

