package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies;

import javafx.geometry.BoundingBox;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.EnemyType;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Projectile;

public class BasicEnemy extends Enemy {
    private long lastShotTime;
    private final long shotInterval;

    public BasicEnemy(double x, double y, int health, long lastShotTime) {
        super(x, y, health, EnemyType.BASIC);
        this.shotInterval = 8000 + (long)(Math.random() * 4000);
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
            double projectileSpeed = 4;
            return new Projectile(x+ImageId.BASICENEMY.getWidth()/2,
                    y+ImageId.BASICENEMY.getHeight(), projectileSpeed);        }
        return null;

    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.BASICENEMY.getWidth(), ImageId.BASICENEMY.getHeight());
    }
}


