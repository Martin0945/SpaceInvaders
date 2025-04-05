package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public enum ImageId {

    BASICENEMY("BasicEnemy.png", 40,32),
    STRONGENEMY("StrongEnemy.png", 40, 32),
    TANKENEMY("TankEnemy.png", 40, 32),
    BOSS("Boss.png", 150, 60),
    PLAYER("Player.png", 60, 30),
    HEART("Heart.png",20,20),
    TIMESTWO("Timestwo.png",20,20),
    BOMB("Bomb.png",20,20);

    private final String fileName;
    private double width;
    private double height;

    ImageId(String fileName, double width, double height) {
        this.fileName = fileName;
        this.width = width;
        this.height = height;
    }

    public String getFileName() {
        return fileName;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

}
