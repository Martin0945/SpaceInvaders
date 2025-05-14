package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs;

import java.util.List;

public class GameData {
    private double playerX;
    private double playerY;
    private double score;
    private int level;
    private int lives;
    private int numBasicEnemies;
    private int numStrongEnemies;
    private int numTankEnemies;
    private int numMultipliers;
    private int numBombs;

    private List<Double> basicEnemyX;
    private List<Double> basicEnemyY;
    private List<Double> strongEnemyX;
    private List<Double> strongEnemyY;
    private List<Double> tankEnemyX;
    private List<Double> tankEnemyY;

    public double getPlayerX() {
        return playerX;
    }

    public void setPlayerX(double playerX) {
        this.playerX = playerX;
    }

    public double getPlayerY() {
        return playerY;
    }

    public void setPlayerY(double playerY) {
        this.playerY = playerY;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getNumBasicEnemies() {
        return numBasicEnemies;
    }

    public void setNumBasicEnemies(int numBasicEnemies) {
        this.numBasicEnemies = numBasicEnemies;
    }

    public int getNumStrongEnemies() {
        return numStrongEnemies;
    }

    public void setNumStrongEnemies(int numStrongEnemies) {
        this.numStrongEnemies = numStrongEnemies;
    }

    public int getNumTankEnemies() {
        return numTankEnemies;
    }

    public void setNumTankEnemies(int numTankEnemies) {
        this.numTankEnemies = numTankEnemies;
    }

    public int getNumMultipliers() {
        return numMultipliers;
    }

    public void setNumMultipliers(int numMultipliers) {
        this.numMultipliers = numMultipliers;
    }

    public int getNumBombs() {
        return numBombs;
    }

    public void setNumBombs(int numBombs) {
        this.numBombs = numBombs;
    }

    public List<Double> getBasicEnemyX() {
        return basicEnemyX;
    }

    public void setBasicEnemyX(List<Double> basicEnemyX) {
        this.basicEnemyX = basicEnemyX;
    }

    public List<Double> getBasicEnemyY() {
        return basicEnemyY;
    }

    public void setBasicEnemyY(List<Double> basicEnemyY) {
        this.basicEnemyY = basicEnemyY;
    }

    public List<Double> getStrongEnemyX() {
        return strongEnemyX;
    }

    public void setStrongEnemyX(List<Double> strongEnemyX) {
        this.strongEnemyX = strongEnemyX;
    }

    public List<Double> getStrongEnemyY() {
        return strongEnemyY;
    }

    public void setStrongEnemyY(List<Double> strongEnemyY) {
        this.strongEnemyY = strongEnemyY;
    }

    public List<Double> getTankEnemyX() {
        return tankEnemyX;
    }

    public void setTankEnemyX(List<Double> tankEnemyX) {
        this.tankEnemyX = tankEnemyX;
    }

    public List<Double> getTankEnemyY() {
        return tankEnemyY;
    }

    public void setTankEnemyY(List<Double> tankEnemyY) {
        this.tankEnemyY = tankEnemyY;
    }
}
