package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class StrongEnemy extends Enemy{
    public StrongEnemy(double x, double y, int health) {
        super(x, y, health, EnemyType.STRONG);
    }

    public Projectile shoot(){return null;}

    @Override
    public void move() {}

    @Override
    public void takeDamage(int dmg) {}

    @Override
    public ImageId getImageId() {
        return ImageId.STRONGENEMY;
    }
}
