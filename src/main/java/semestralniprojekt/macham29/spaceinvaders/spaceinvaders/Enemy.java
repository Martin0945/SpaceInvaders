package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public abstract class Enemy extends Entity {
    private final EnemyType type;

    private long lastShotTime;
    private long shotInterval;


    public Enemy(double x, double y, int health, EnemyType type) {
        super(x, y, health);
        this.type = type;
    }

    public EnemyType getType() {
        return type;
    }

    public abstract ImageId getImageId();


    public abstract void move(double enemyMoveSpeed, boolean movingRight);

    public Projectile shoot(){
        return null;
    }

    public abstract BoundingBox getBoundingBox();

    public long getLastShotTime() {
        return lastShotTime;
    }

    public long getShotInterval() {
        return shotInterval;
    }

    public void setLastShotTime(long lastShotTime) {
        this.lastShotTime = lastShotTime;
    }
}
