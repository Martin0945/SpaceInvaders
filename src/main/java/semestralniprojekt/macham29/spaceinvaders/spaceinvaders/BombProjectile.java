package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class BombProjectile extends Projectile {
    public BombProjectile(double x, double y, double speed) {
        super(x, y, speed);
    }

    @Override
    public void render(GraphicsContext gc) {
    }

    public void explode() {}

}

