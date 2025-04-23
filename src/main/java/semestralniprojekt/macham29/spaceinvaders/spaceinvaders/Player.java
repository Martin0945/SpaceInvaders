package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.geometry.BoundingBox;
import javafx.scene.canvas.GraphicsContext;

import java.util.logging.Logger;

public class Player extends Entity {
    private static final Logger logger = Logger.getLogger(Player.class.getName());


    private Inventory inventory;
    private double speed = 20;
    private double projectileSpeed = 8;

    public Player(double x, double y) {
        super(x, y, 3);
        this.inventory = new Inventory();
    }

    public void moveLeft() {
        if (x-speed > 0) {
            x-=speed;
            logger.fine("Moving left to " + x);
        }
        else {
            logger.info("Player is trying to move out of bounds "+x);
        }
    }

    public void moveRight() {
        if (x + speed < ImageId.BACKGROUND.getWidth() - ImageId.PLAYER.getWidth()) {
            x+=speed;
            logger.fine("Moving right to " + x);

        }
        else {
            logger.info("Player is trying to move out of bounds "+x);
        }
    }

    public Projectile shoot(){
        logger.fine("Player shot a shot at " + x + " " + y);
        return new Projectile(x + ImageId.PLAYER.getWidth()/2, y, projectileSpeed);
    }


    public void loseLife() { health--; }

    public void addLife() {
        logger.fine("Adding life to player");
        health++;
    }

    public void usePowerup(int index) {
        inventory.use(index, this);
    }

    public Inventory getInventory() { return inventory; }

    @Override
    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, ImageId.PLAYER.getWidth(), ImageId.PLAYER.getHeight());
    }
}

