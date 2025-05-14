package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates;

public enum ImageId {

    BASICENEMY("ufo.png", 50,42),
    STRONGENEMY("enemy.png", 50, 42),
    TANKENEMY("TankEnemy.png", 50, 42),
    BOSS("boss.png", 260, 190),
    PLAYER("player3.png", 50, 40),
    HEART("heart.png",60,50),
    TIMESTWO("TimesTwo.png",70,60),
    BOMB("bomb.png",50,40),
    BACKGROUND("background.png",800,600),
    WINSCREEN("winscreen.png",800,600),
    LOSESCREEN("LoseScreen.png",800,600),
    MAINMENU("mainmenu.png",800,600),
    MENU("menu.png",800,600),
    HIGHSCORE("higscoreBGR.png",800,600),
    STARTGAME("startgamebutton.png",258,68),
    BACK("backbutton.png",113,62),
    EXIT("exitbutton.png",11,62),
    EXITLOSE("exitbuttonlose.png",335,98),
    EXITWIN("exitbuttonwin.png",109,58),
    HIGHSCOREBUTTON("highscorebutton.png",197,64),
    PLAYAGAIN("playagainbutton.png",308,62),
    RESET("resetgamebutton.png",258,70),
    RESUME("resumebutton.png",200,65),
    SHOWHIGHSCORE("showhigscorebutton.png",310,63),
    TRYAGAIN("tryagainbutton.png",335,106),
    SAVE("savebutton.png",111,62),
    LOAD("loadbutton.png",111,62);

    private final String fileName;
    private final double width;
    private final double height;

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
