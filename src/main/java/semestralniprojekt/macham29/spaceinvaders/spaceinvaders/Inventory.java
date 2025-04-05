package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Powerup> powerups;

    public Inventory() {
        powerups = new ArrayList<>();
    }

    public void add(Powerup p) {
        powerups.add(p);
    }

    public void use(int index, Player player) {
        if (index >= 0 && index < powerups.size()) {
            powerups.get(index).activate(player);
            powerups.remove(index);
        }
    }

    public List<Powerup> getPowerups() {
        return powerups;
    }
}

