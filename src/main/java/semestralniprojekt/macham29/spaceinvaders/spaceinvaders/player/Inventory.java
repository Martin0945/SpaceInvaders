package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Inventory {
    private static final Logger logger = Logger.getLogger(Inventory.class.getName());

    private final List<Powerup> multipliers = new ArrayList<>();
    private final List<Powerup> bombs = new ArrayList<>();

    public void addMult(Powerup p) {
        logger.fine("Adding multiplier");
        multipliers.add(p);
    }

    public void addBomb(Powerup p) {
        logger.fine("Adding bomb");
        bombs.add(p);
    }

    public List<Powerup> getMultipliers() {
        return multipliers;
    }

    public void useMultiplier() {
        if (!multipliers.isEmpty()) {
            logger.fine("Using multiplier");
            multipliers.remove(0);
        }
    }

    public void useBomb() {
        if (!bombs.isEmpty()) {
            logger.fine("Using bomb");
            bombs.remove(0);
        }
    }

    public List<Powerup> getBombs() {
        return bombs;
    }
}

