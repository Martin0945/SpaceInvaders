package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class BasicEnemy extends Enemy{

    public BasicEnemy(int x, int y, int health) {
        super(x, y, health);
    }

    public Projectile shoot(){return null;}

    @Override
    public void move() {}

    @Override
    public void takeDamage(int dmg) {}

    @Override
    public void render(GraphicsContext gc) {}


}
