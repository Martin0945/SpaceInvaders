package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player;


import javafx.geometry.BoundingBox;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies.Enemy;

public class BombProjectile extends Powerup {
    public BombProjectile(double x, double y) {
        super(x, y);
    }

    public void updateShot(double speed){
        y -= speed;
    }

    public boolean isInExplosionRange(Enemy e) {
        double dx = Math.abs(e.getX() - x);
        double dy = Math.abs(e.getY() - y);
        return dx <= 100 && dy <= 100;
    }

    public boolean isOffScreen() {
        return y < 0;
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x,y, ImageId.BOMB.getWidth(), ImageId.BOMB.getHeight());
    }
}

