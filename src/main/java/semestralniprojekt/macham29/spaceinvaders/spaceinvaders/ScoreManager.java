package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public class ScoreManager {
    private double highScore = 0;

    public void saveScore(double score) {
        if (score > highScore) {
            highScore = score;
        }
    }

    public double getHighScore() {
        return highScore;
    }

    public void reset() {
        highScore = 0;
    }
}
