package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

import java.util.ArrayList;
import java.util.List;

public class StrongEnemy extends Enemy{
    private double projectileSpeed =4;
    private long lastShotTime = 0;
    private long shotInterval;

    public StrongEnemy(double x, double y, int health, long lastShotTime) {
        super(x, y, health, EnemyType.STRONG);
        this.shotInterval = 8000 + (long)(Math.random() * 4000);
        this.lastShotTime = lastShotTime - (long)(Math.random()*shotInterval);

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
        return null;
    }

    public List<Projectile> shootStrong() {
        long now = System.currentTimeMillis();
        if (now - lastShotTime >= shotInterval + Math.random() * 1000) {
            lastShotTime = now;
            List <Projectile> projectiles = new ArrayList<>();
            projectiles.add(new Projectile(x+ImageId.STRONGENEMY.getWidth()/2,
                    y+ImageId.STRONGENEMY.getHeight(),projectileSpeed));
            projectiles.add(new LeftShot(x,
                    y+ImageId.STRONGENEMY.getHeight(),projectileSpeed));
            projectiles.add(new RightShot(x+ImageId.STRONGENEMY.getWidth(),
                    y+ImageId.STRONGENEMY.getHeight(),projectileSpeed));

            return projectiles;
        }
        return null;
    }


    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.STRONGENEMY.getWidth(), ImageId.STRONGENEMY.getHeight());
    }
}
