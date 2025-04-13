package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class Player extends Entity {
    private Inventory inventory;
    private double speed = 5;

    public Player(double x, double y) {
        super(x, y, 3);
        this.inventory = new Inventory();
    }

    public void spawnPlayer(){
        x = ImageId.BACKGROUND.getWidth()/2;
        y = 20;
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

    @Override
    public void render(GraphicsContext gc) {
    }



    public void loseLife() { health--; }
    public int getLives() { return health; }

    public void usePowerup(int index) {
        inventory.use(index, this);
    }

    public Inventory getInventory() { return inventory; }

    public void addLife() { health++; }


    /*
    public static void main(String[] args) {
        Player player = new Player(0, 0);
        player.spawnPlayer();
        player.moveLeft();
        player.moveRight();
        player.moveLeft();
        player.moveLeft();
        player.moveLeft();
        player.moveLeft();

    }

     */
}

