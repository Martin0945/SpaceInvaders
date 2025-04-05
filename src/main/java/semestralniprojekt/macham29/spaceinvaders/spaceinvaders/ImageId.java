package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public enum ImageId {
    BASICENEMY("BasicEnemy.png"),
    STRONGENEMY("StrongEnemy.png"),
    TANKENEMY("TankEnemy.png"),
    BOSS("Boss.png"),
    PLAYER("Player.png"),
    HEART("Heart.png"),
    TIMESTWO("Timestwo.png"),
    BOMB("Bomb.png");

    private final String fileName;
    private double width;
    private double height;

    ImageId(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}
