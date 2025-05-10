package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player;

import java.util.logging.Logger;
import javafx.geometry.BoundingBox;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;

public class Projectile {
    private static final Logger logger = Logger.getLogger(Projectile.class.getName());

    public double x, y;
    public double speed;
    private final double width = 5;
    private final double height = 10;

    public Projectile(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public boolean isOffScreen(){
        return y < 0;
    }

    public void update() {
        y -= speed;

    }

    public void updateEnemy() {
        y += speed;
    }


    public boolean isEnemyShotOffScreen(){
        return y > ImageId.BACKGROUND.getHeight();
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, width, height);
    }
}

