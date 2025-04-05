package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public abstract class Powerup {
    protected int x, y;

    public Powerup(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract void activate(Player player);
    public abstract void render(GraphicsContext gc);
}

