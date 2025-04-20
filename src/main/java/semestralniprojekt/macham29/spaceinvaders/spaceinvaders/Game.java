package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Projectile> projectiles;
    private double score;
    private GameState gameState;
    Player player;

    private List<Enemy> enemies;
    private int basicCount = 15;
    private int strongCount = 17;
    private int tankCount = 12;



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
        spawnEnemies();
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

    public void spawnEnemies() {
        enemies = new ArrayList<>();
        int offset = 0;

        for (int i = 0; i < basicCount; i++) {
            if(i < 10){
                enemies.add(new BasicEnemy(100+i*(ImageId.BASICENEMY.getWidth()+10),100,1));
            }else if (i < 20){
                enemies.add(new BasicEnemy(100+offset*(ImageId.BASICENEMY.getWidth()+10),120+ImageId.BASICENEMY.getHeight(),1));
                offset++;
            }
        }
        offset = 0;
        for (int i = 0; i < strongCount; i++) {
            if(i < 10){
                enemies.add(new StrongEnemy(100+i*(ImageId.STRONGENEMY.getWidth()+10),120+enemies.getFirst().getY(),1));
            }else if (i < 20){
                enemies.add(new StrongEnemy(100+offset*(ImageId.STRONGENEMY.getWidth()+10),140+ImageId.STRONGENEMY.getHeight()+enemies.getFirst().getY(),1));
                offset++;
            }
        }
        offset=0;
        for (int i = 0; i < tankCount; i++) {
            if(i < 10){
                enemies.add(new TankEnemy(100+i*(ImageId.TANKENEMY.getWidth()+10),120+enemies.get(basicCount).getY(),1));
            }else if (i < 20){
                enemies.add(new TankEnemy(100+offset*(ImageId.TANKENEMY.getWidth()+10),140+ImageId.TANKENEMY.getHeight()+enemies.get(basicCount).getY(),1));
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

