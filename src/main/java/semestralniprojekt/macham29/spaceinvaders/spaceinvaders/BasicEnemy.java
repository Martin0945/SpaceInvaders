package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class BasicEnemy extends Enemy{
    public BasicEnemy(int x, int y, int health, EnemyType type) {
        super(x, y, health, EnemyType.BASIC);
    }


    public Projectile shoot(){return null;}

    @Override
    public void move() {}

    @Override
    public void takeDamage(int dmg) {}

    @Override
    public void render(GraphicsContext gc) {}


}
