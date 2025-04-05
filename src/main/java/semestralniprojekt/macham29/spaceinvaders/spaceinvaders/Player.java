package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class Player extends Entities {
    private Inventory inventory;

    public Player(int x, int y) {
        super(x, y, 3);
        this.inventory = new Inventory();
    }

    @Override
    public void move() {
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
}

