package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class StrongEnemy extends Enemy{
    private double projectileSpeed =5;
    private long lastShotTime = 0;
    private long shotInterval = 2000;

    public StrongEnemy(double x, double y, int health) {
        super(x, y, health, EnemyType.STRONG);
    }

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
    public Projectile shoot() {
        return new Projectile(x,y,projectileSpeed);
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.STRONGENEMY.getWidth(), ImageId.STRONGENEMY.getHeight());
    }
}
