package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Projectile> projectiles;
    private double score;
    private GameState gameState;
    Player player;

    private List<Enemy> enemies;
    private int basEneCount = 15;



    public void addScore(double points) {
        score += points;
    }

    public double getScore() {
        return score;
    }

    public void start() {
        player = new Player(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2,550);
        gameState = GameState.PLAYING;
        projectiles = new ArrayList<>();
        score = 0;
        spawnEnemies(basEneCount);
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

    public void spawnEnemies(int count) {
        enemies = new ArrayList<>();
        int offset = 0;
        for (int i = 0; i < count; i++) {
            if(i < 10){
                enemies.add(new BasicEnemy(100+i*(ImageId.BASICENEMY.getWidth()+10),100,1));
            }else{
                enemies.add(new BasicEnemy(100+offset*(ImageId.BASICENEMY.getWidth()+10),120+ImageId.BASICENEMY.getHeight(),1));
                offset++;
            }
        }
    }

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

    public List<Enemy> getEnemies() {
        return enemies;
    }
}

