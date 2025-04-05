package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.scene.canvas.GraphicsContext;

public class ExtraLife extends Powerup{
    public ExtraLife(int x, int y) {
        super(x, y);
    }

    @Override
    public void render(GraphicsContext gc) {}

    @Override
    public void activate(Player player) {
        player.addLife();
    }
}
