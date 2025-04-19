package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class Boss extends Enemy{
    public Boss(int x, int y, int health) {
        super(x, y, health, EnemyType.BOSS);
    }

    public Projectile shoot(){return null;}

    @Override
    public void move() {}

    @Override
    public void takeDamage(int dmg) {}

    @Override
    public ImageId getImageId() {
        return ImageId.BOSS;
    }
}
