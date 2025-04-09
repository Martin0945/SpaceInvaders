package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.List;

public class Level {
    private LevelConfig config;
    private List<Enemy> enemies;

    public Level(LevelConfig config, List<Enemy> enemies, boolean hasBoss) {
        this.config = config;
        this.enemies = enemies;
    }

    public void generateEnemies(){}

    public List<Enemy> getEnemies(){return enemies;}

    public LevelConfig getConfig(){return config;}

    public boolean isCompleted(){return false;}
}
