package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;
import java.util.logging.Logger;

public class Player extends Entity {
    private static final Logger logger = Logger.getLogger(Player.class.getName());

    private final double speed;

    public Player(double x, double y, double speed) {
        super(x, y, 3);
        this.speed = speed;
    }

    public void moveLeft() {
        if (x-speed > 0) {
            x-=speed;
            logger.finer("Moving left to " + x);
        } else {
            logger.fine("Player is trying to move out of bounds "+x);
        }
    }

    public void moveRight() {
        if (x + speed < ImageId.BACKGROUND.getWidth() - ImageId.PLAYER.getWidth()) {
            x+=speed;
            logger.finer("Moving right to " + x);
        } else {
            logger.fine("Player is trying to move out of bounds "+x);
        }
    }

    public Projectile shoot(){
        logger.finer("Player shot a shot at " + x + " " + y);
        double projectileSpeed = 8;
        return new Projectile(x + ImageId.PLAYER.getWidth()/2, y, projectileSpeed);
    }

    public void addLife() {
        health++;
    }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.PLAYER.getWidth(), ImageId.PLAYER.getHeight());
    }
}

