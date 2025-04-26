package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public class LevelConfig {
    private final int basicCount;
    private final int strongCount;
    private final int tankCount;

    public LevelConfig(int basicCount, int strongCount, int tankCount) {
        this.basicCount = basicCount;
        this.strongCount = strongCount;
        this.tankCount = tankCount;
    }

    public int getBasicCount() {
        return basicCount;
    }

    public int getStrongCount() {
        return strongCount;
    }

    public int getTankCount() {
        return tankCount;
    }
}
