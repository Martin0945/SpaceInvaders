package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs;

import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies.DropChances;

import java.util.ArrayList;
import java.util.List;

public class GameConfig {
    public DropChances dropChances = new DropChances();
    public List<LevelConfig> levels = new ArrayList<>();

    private double enemyMoveSpeed;
    private double playerSpeed;
    private double powerupSpeed;
    private double bombShotSpeed;

    private double pointsMultiplier;
    private long multiplierDuration;

    private double basicPoints;
    private double strongPoints;
    private double tankPoints;
    private int enemyProjectileDMG;

    private int basicHealth;
    private int strongHealth;
    private int tankHealth;

    private int playerProjectileDMG;
    private int bombDamage;

    public GameConfig() {
    }

    public DropChances getDropChances() {
        return dropChances;
    }

    public List<LevelConfig> getLevels() {
        return levels;
    }

    public double getEnemyMoveSpeed() {return enemyMoveSpeed;}

    public double getPlayerSpeed() {return playerSpeed;}

    public double getPowerupSpeed() {return powerupSpeed;}

    public double getBombShotSpeed() {return bombShotSpeed;}

    public double getPointsMultiplier() {
        return pointsMultiplier;
    }

    public long getMultiplierDuration() {
        return multiplierDuration;
    }

    public int getStrongHealth() {
        return strongHealth;
    }

    public int getBasicHealth() {
        return basicHealth;
    }

    public int getTankHealth() {
        return tankHealth;
    }


    public int getPlayerProjectileDMG() {
        return playerProjectileDMG;
    }

    public double getBasicPoints() {
        return basicPoints;
    }

    public double getStrongPoints() {
        return strongPoints;
    }

    public double getTankPoints() {
        return tankPoints;
    }

    public int getBombDamage() {
        return bombDamage;
    }

    public int getEnemyProjectileDMG() {
        return enemyProjectileDMG;
    }
}
