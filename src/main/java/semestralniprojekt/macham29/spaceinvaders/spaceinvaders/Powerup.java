package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public abstract class Powerup {
    double x, y;

    public Powerup(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public abstract void activate(Player player);

    public void update(double speed) {
        y += speed;
    }

    public abstract BoundingBox getBoundingBox();


    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}

