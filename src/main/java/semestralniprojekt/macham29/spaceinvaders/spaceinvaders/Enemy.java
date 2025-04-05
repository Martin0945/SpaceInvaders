package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public abstract class Enemy extends Entities{
    public Enemy(int x, int y, int health) {
        super(x, y, health);
    }

    public abstract Projectile shoot();



}
