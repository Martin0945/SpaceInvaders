package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public abstract class Entities {
    protected int x, y;
    protected int health;

    public Entities(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    public abstract void move();
    public abstract void render(GraphicsContext gc);

    public void takeDamage(int dmg) {
        health -= dmg;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getHealth() { return health; }
}

