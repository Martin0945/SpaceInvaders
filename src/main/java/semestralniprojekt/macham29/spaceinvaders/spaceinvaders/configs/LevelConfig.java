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

    public void setBasic(int basicCount) {
        this.basic = basicCount;
    }

    public void setStrong(int strongCount) {
        this.strong = strongCount;
    }

    public void setTank(int tankCount) {
        this.tank = tankCount;
    }
}

