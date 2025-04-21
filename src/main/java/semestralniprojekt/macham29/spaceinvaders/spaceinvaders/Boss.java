package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class Boss extends Enemy{
    public Boss(int x, int y, int health) {
        super(x, y, health, EnemyType.BOSS);
    }

    public Projectile shoot(){return null;}

    @Override
    public void move(double enemyMoveSpeed, boolean movingRight) {}

    @Override
    public ImageId getImageId() {
        return ImageId.BOSS;
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.BOSS.getWidth(), ImageId.BOSS.getHeight());
    }
}
