package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class ScoreMultiplier extends Powerup{
    public ScoreMultiplier(double x, double y) {
        super(x, y);
    }

    @Override
    public void activate(Player player) {}

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.TIMESTWO.getWidth(), ImageId.TIMESTWO.getHeight());
    }
}
