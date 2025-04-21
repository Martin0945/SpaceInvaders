package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class StrongEnemy extends Enemy{
    public StrongEnemy(double x, double y, int health) {
        super(x, y, health, EnemyType.STRONG);
    }

    public Projectile shoot(){return null;}

    @Override
    public void move(double moveSpeed, boolean movingRight) {
        if (movingRight) {
            x += moveSpeed;
        } else {
            x -= moveSpeed;
        }
    }

    @Override
    public ImageId getImageId() {
        return ImageId.STRONGENEMY;
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.STRONGENEMY.getWidth(), ImageId.STRONGENEMY.getHeight());
    }
}
