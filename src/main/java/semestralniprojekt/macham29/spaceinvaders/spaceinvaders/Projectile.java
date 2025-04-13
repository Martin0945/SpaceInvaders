package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class Projectile {
    private double x, y;
    private double speed;
    private double width = 5;
    private double height = 10;

    public Projectile(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public void render(GraphicsContext gc) {
    }

    public boolean isOffScrean(){
        return y < 0;
    }

    public void update() {
        y -= speed;
        System.out.println("shot is at " + getX() + " " + getY());
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}

