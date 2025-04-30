package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;


import javafx.geometry.BoundingBox;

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
        if(y < 0) {
            System.out.println("removed");
            return true;
        }
        return false;
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x,y,ImageId.BOMB.getWidth(), ImageId.BOMB.getHeight());
    }
}

