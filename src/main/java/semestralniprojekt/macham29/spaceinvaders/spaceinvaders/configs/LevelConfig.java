package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs;

public class LevelConfig {
    int basic;
    int strong;
    int tank;

    public LevelConfig(int basicCount, int strongCount, int tankCount) {
        this.basic = basicCount;
        this.strong = strongCount;
        this.tank = tankCount;
    }

    public LevelConfig() {
    }

    public int getBasicCount() {
        return basic;
    }

    public int getStrongCount() {
        return strong;
    }

    public int getTankCount() {
        return tank;
    }

    public void setBasic(int basic) {
        this.basic = basic;
    }

    public void setStrong(int strong) {
        this.strong = strong;
    }

    public void setTank(int tank) {
        this.tank = tank;
    }
}

