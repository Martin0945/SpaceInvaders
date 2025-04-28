package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public abstract class Powerup {
    private double x, y;

    public Powerup(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public abstract void activate(Player player);

    public void update(double speed) {
        y += speed;
    }


    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}

