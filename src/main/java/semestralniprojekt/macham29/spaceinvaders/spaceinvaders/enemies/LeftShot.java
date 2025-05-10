package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies;

import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Projectile;

public class LeftShot extends Projectile {

    public LeftShot(double x, double y, double speed) {
        super(x, y, speed);
    }

    public void shootLeft(){
            y += speed;
            x -= speed;
        }

}
