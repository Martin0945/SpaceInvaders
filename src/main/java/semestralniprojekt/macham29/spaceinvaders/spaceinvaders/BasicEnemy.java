package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;

public class BasicEnemy extends Enemy {
    //private boolean movingRight = false;

    public BasicEnemy(double x, double y, int health) {
        super(x, y, health, EnemyType.BASIC);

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
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.BASICENEMY.getWidth(), ImageId.BASICENEMY.getHeight());
    }
}


