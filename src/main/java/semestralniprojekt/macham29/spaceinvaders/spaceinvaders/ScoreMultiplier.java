package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;
import javafx.scene.canvas.GraphicsContext;

public class ScoreMultiplier extends Powerup{
    public ScoreMultiplier(int x, int y) {
        super(x, y);
    }

    @Override
    public void activate(Player player) {}

    @Override
    public BoundingBox getBoundingBox() {
        return null;
    }
}
