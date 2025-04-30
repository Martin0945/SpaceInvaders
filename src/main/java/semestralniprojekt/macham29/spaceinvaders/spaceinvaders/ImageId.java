package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

public enum ImageId {

    BASICENEMY("ufo.png", 50,42),
    STRONGENEMY("enemy.png", 50, 42),
    TANKENEMY("tankenemy.png", 50, 42),
    BOSS("boss.png", 260, 190),
    PLAYER("player3.png", 50, 40),
    HEART("heart.png",60,50),
    TIMESTWO("Timestwo.png",70,60),
    BOMB("Bomb.png",50,40),
    BACKGROUND("background.png",800,600),
    WINSCREEN("winScreen.png",800,600),
    LOSESCREEN("losescreen.png",800,600),
    MAINMENU("mainmenu.png",800,600),
    MENU("menu.png",800,600);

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
