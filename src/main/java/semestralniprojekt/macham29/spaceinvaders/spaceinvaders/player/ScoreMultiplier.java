package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player;

import javafx.geometry.BoundingBox;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;

public class ScoreMultiplier extends Powerup{
    public ScoreMultiplier(double x, double y) {
        super(x, y);
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.TIMESTWO.getWidth(), ImageId.TIMESTWO.getHeight());
    }
}
