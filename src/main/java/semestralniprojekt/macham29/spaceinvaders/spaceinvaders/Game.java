package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

import java.util.List;

public class Game {
    private Player player;
    private List<Enemy> enemies;
    private List<Projectile> projectiles;
    private List<Powerup> powerups;
    private List<Level> levels;
    private int currentLevelIndex;
    private double score = 0;

    public Game(Player player, List<Enemy> enemies, List<Projectile> projectiles, List<Powerup> powerups, double score) {
        this.player = player;
        this.enemies = enemies;
        this.projectiles = projectiles;
        this.powerups = powerups;
        this.score = score;
    }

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

    public Level getCurrentLevel() {
        return levels.get(currentLevelIndex);
    }

    public void render(GraphicsContext gc) {
    }

    public Player getPlayer() { return player; }
}

