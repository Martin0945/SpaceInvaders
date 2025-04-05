package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class Projectile {
    private double x, y;
    private double speed;

    public Projectile(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public void move() {
    }

    public void render(GraphicsContext gc) {
    }

    public double getX() { return x; }
    public double getY() { return y; }
}

