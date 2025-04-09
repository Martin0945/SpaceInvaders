package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public class LevelConfig {
    private int basicEnemyCount;
    private int strongEnemyCount;
    private int tankEnemyCount;
    private double dropChanceBasic;
    private double dropChanceStrong;
    private double dropChanceTank;
    private boolean hasBoss;

    public LevelConfig(int basicEnemyCount, int strongEnemyCount, int tankEnemyCount, double dropChanceBasic, double dropChanceStrong, double dropChanceTank, boolean hasBoss) {
        this.basicEnemyCount = basicEnemyCount;
        this.strongEnemyCount = strongEnemyCount;
        this.tankEnemyCount = tankEnemyCount;
        this.dropChanceBasic = dropChanceBasic;
        this.dropChanceStrong = dropChanceStrong;
        this.dropChanceTank = dropChanceTank;
        this.hasBoss = hasBoss;
    }

    public int getBasicEnemyCount() {
        return basicEnemyCount;
    }

    public int getStrongEnemyCount() {
        return strongEnemyCount;
    }

    public int getTankEnemyCount() {
        return tankEnemyCount;
    }

    public double getDropChanceBasic() {
        return dropChanceBasic;
    }

    public double getDropChanceStrong() {
        return dropChanceStrong;
    }

    public double getDropChanceTank() {
        return dropChanceTank;
    }

    public boolean isHasBoss() {
        return hasBoss;
    }
}
