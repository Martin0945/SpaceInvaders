package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies;

import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.EnemyType;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Projectile;

public abstract class Enemy extends Entity {
    private final EnemyType type;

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


}
