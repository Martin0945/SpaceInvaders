package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public abstract class Enemy extends Entity {
    private final EnemyType type;

    public Enemy(int x, int y, int health, EnemyType type) {
        super(x, y, health);
        this.type = type;
    }

    public EnemyType getType() {
        return type;
    }

    public void move(){}

    public abstract Projectile shoot();



}
