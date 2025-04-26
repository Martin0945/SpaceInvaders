package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class TankEnemy extends Enemy{
    private double projectileSpeed = 3;
    private long lastShotTime = 0;
    private long shotInterval;

    public TankEnemy(double x, double y, int health, long lastShotTime) {
        super(x, y, health, EnemyType.TANK);
        this.shotInterval = 8000 + (long)(Math.random() * 6000);
        this.lastShotTime = lastShotTime - (long)(Math.random()*shotInterval);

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
    public ImageId getImageId() {
        return ImageId.TANKENEMY;
    }

    @Override
    public Projectile shoot() {
        long now = System.currentTimeMillis();
        if (now - lastShotTime >= shotInterval + Math.random()*1000) {
            lastShotTime = now;
            return new Projectile(x+ImageId.TANKENEMY.getWidth()/2,
                    y+ImageId.TANKENEMY.getHeight(),projectileSpeed);        }
        return null;

    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.TANKENEMY.getWidth(), ImageId.TANKENEMY.getHeight());
    }

}
