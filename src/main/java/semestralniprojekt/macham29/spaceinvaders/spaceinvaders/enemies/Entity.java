package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies;

import javafx.geometry.BoundingBox;

public abstract class Entity {
    protected double x, y;
    protected int health;

    public Entity(double x, double y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    public void takeDamage(int dmg) {
        health -= dmg;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getHealth() { return health; }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public abstract BoundingBox getBoundingBox();

}

