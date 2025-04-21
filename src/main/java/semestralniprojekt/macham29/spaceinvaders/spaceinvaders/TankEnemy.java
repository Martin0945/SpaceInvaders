package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class TankEnemy extends Enemy{
    public TankEnemy(double x, double y, int health) {
        super(x, y, health, EnemyType.TANK);
    }

    public Projectile shoot(){return null;}

    @Override
    public void move(double moveSpeed, boolean movingRight) {
        if (!movingRight) {
            x -= moveSpeed;
        } else {
            x += moveSpeed;
        }
    }

    @Override
    public ImageId getImageId() {
        return ImageId.TANKENEMY;
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.TANKENEMY.getWidth(), ImageId.TANKENEMY.getHeight());
    }
}
