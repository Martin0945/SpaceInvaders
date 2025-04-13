package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class Player extends Entity {
    private Inventory inventory;
    private double speed = 20;
    private double projectileSpeed = 8;

    public Player(double x, double y) {
        super(x, y, 3);
        this.inventory = new Inventory();
    }

    public void moveLeft() {
        if (x > 0) {
            x-=speed;
            System.out.println("Player positon after moving left: "+getX());
        }
        else {
            System.out.println("Player is at the left border: " + getX());
        }
    }

    public void moveRight() {
        if (x < ImageId.BACKGROUND.getWidth() - ImageId.PLAYER.getWidth()) {
            x+=speed;
            System.out.println("Player positon after moving right: "+getX());
        }
        else {
            System.out.println("Player is at the right border: " + getX());
        }
    }

    public Projectile shoot(){
        System.out.println("Player shot a shot at: "+getX());
        return new Projectile(getX() + ImageId.PLAYER.getWidth()/2, getY(), projectileSpeed);
    }

    @Override
    public void render(GraphicsContext gc) {
    }

    public void loseLife() { health--; }
    public void addLife() { health++; }

    public void usePowerup(int index) {
        inventory.use(index, this);
    }

    public Inventory getInventory() { return inventory; }

    public static void main(String[] args) {
        Player p = new Player(ImageId.PLAYER.getWidth(), ImageId.PLAYER.getHeight());
        p.shoot();
    }
}

