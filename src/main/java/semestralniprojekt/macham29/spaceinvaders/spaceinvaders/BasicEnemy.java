package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class BasicEnemy extends Enemy {
    private double projectileSpeed = 4;
    private long lastShotTime = 0;
    private long shotInterval;

    public BasicEnemy(double x, double y, int health, long lastShotTime) {
        super(x, y, health, EnemyType.BASIC);
        this.shotInterval = 6000 + (long)(Math.random() * 4000);
        this.lastShotTime = lastShotTime - (long)(Math.random()*shotInterval);

    }

    @Override
    public ImageId getImageId() {
        return ImageId.BASICENEMY;
    }

    @Override
    public void move(double moveSpeed, boolean movingRight) {
        if (!movingRight) {
            x -= moveSpeed;
        } else {
            x += moveSpeed;
        }
    }

    @Override
    public Projectile shoot() {
        long now = System.currentTimeMillis();
        if (now - lastShotTime >= shotInterval) {
            lastShotTime = now;
            return new Projectile(x+ImageId.BASICENEMY.getWidth()/2,
                    y+ImageId.BASICENEMY.getHeight(),projectileSpeed);        }
        return null;

    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.BASICENEMY.getWidth(), ImageId.BASICENEMY.getHeight());
    }
}


