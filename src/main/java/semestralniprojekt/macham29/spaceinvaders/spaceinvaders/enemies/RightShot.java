package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies;

import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Projectile;

public class RightShot extends Projectile {
    public RightShot(double x, double y, double speed) {
        super(x, y, speed);
    }

    public void shootRight(){
        y += speed;
        x += speed;
    }
}
