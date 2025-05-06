package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<Powerup> multipliers = new ArrayList<>();
    private final List<Powerup> bombs = new ArrayList<>();

    public void addMult(Powerup p) {
        multipliers.add(p);
    }

    public void addBomb(Powerup p) {
        bombs.add(p);
    }

    public List<Powerup> getMultipliers() {
        return multipliers;
    }

    public void useMultiplier() {
        if (!multipliers.isEmpty()) {
            multipliers.remove(0);
        }
    }

    public void useBomb() {
        if (!bombs.isEmpty()) {
            bombs.remove(0);
        }
    }

    public List<Powerup> getBombs() {
        return bombs;
    }
}

