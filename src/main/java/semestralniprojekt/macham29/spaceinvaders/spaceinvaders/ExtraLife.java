package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;
import javafx.scene.canvas.GraphicsContext;

public class ExtraLife extends Powerup{
    public ExtraLife(double x, double y) {
        super(x, y);
    }

    @Override
    public void activate(Player player) {
        player.addLife();
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.HEART.getWidth(), ImageId.HEART.getHeight());
    }
}
