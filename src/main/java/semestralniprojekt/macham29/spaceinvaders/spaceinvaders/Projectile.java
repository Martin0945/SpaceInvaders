package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.logging.Logger;
import javafx.geometry.BoundingBox;

public class Projectile {
    private static final Logger logger = Logger.getLogger(Player.class.getName());

    double x, y;
    double speed;
    private double width = 5;
    private double height = 10;

    public Projectile(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public boolean isOffScrean(){
        return y < 0;
    }

    public void update() {
        y -= speed;
        logger.fine("Projectile is at " + x + " " + y);
        if(y<0){
            logger.warning("Projectile is out of bounds at " + x + " " + y);
        }
    }

    public void updateEnemy() {
        y += speed;
        //logger.fine("Projectile is at " + x + " " + y);
        if(y>ImageId.BACKGROUND.getHeight()){
            logger.warning("Projectile is out of bounds at " + x + " " + y);
        }
    }

    public void updateStrongEnemy() {
        y += speed;
        //logger.fine("Projectile is at " + x + " " + y);
        if(y>ImageId.BACKGROUND.getHeight()){
            logger.warning("Projectile is out of bounds at " + x + " " + y);
        }
    }

    public boolean isEnemyShotOffScrean(){
        return y > ImageId.BACKGROUND.getHeight();
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public BoundingBox getBoundingBox() {
        return new BoundingBox(x, y, width, height);
    }
}

