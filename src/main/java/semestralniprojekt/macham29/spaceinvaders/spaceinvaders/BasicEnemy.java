package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public class BasicEnemy extends Enemy{
    public BasicEnemy(double x, double y, int health) {
        super(x, y, health, EnemyType.BASIC);
    }

    @Override
    public ImageId getImageId() {
        return ImageId.BASICENEMY;
    }
}
