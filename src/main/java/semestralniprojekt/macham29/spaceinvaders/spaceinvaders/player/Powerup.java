package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player;

import javafx.geometry.BoundingBox;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;

public abstract class Powerup {
    double x, y;

    public Powerup(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void update(double speed) {
        y += speed;
    }

    public boolean isOffScreen(){
     return y >= ImageId.BACKGROUND.getHeight();
    }

    public abstract BoundingBox getBoundingBox();


    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}

