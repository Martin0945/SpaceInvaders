package semestralniprojekt.macham29.spaceinvaders.spaceinvaders.UI;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.*;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs.LogConfig;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies.Enemy;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.EnemyType;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.GameState;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.BombProjectile;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Direction;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Powerup;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Projectile;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;


public class SpaceInvadersUI extends Application {
    private static final Logger logger = Logger.getLogger(SpaceInvadersUI.class.getName());

    private final Game game = new Game();
    private long levelIntroStartTime = 0;

    final double bgrWidth = ImageId.BACKGROUND.getWidth();
    final double bgrHeight = ImageId.BACKGROUND.getHeight();

    private Image bgrImage;
    private Image playerImage;
    private Image heartImage;
    private Image basicImg;
    private Image strongImg;
    private Image tankImg;
    private Image scoreMultImage;
    private Image bombImage;

    Map<EnemyType, Image> enemyImages = new HashMap<>();

    private final Direction direction = new Direction();

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(bgrWidth, bgrHeight);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);

        loadImages();

        MainMenu mainMenu = new MainMenu(game, scene, stage);
        game.setGameState(GameState.MAIN_MENU);

        Menu menu = new Menu(game, scene, stage);
        WinScreen winScreen = new WinScreen(game, scene, stage);
        LoseScreen loseScreen = new LoseScreen(game, scene, stage);
        HighScoreScene highScoreScene = new HighScoreScene(game, scene, stage);

        AnimationTimer timer = new AnimationTimer() {
            public void handle(long now) {
                if(game.getGameState() == GameState.PLAYING) {
                    drawImages(gc, bgrImage, playerImage, heartImage);
                    game.update(direction);

                }else if (game.getGameState() == GameState.PAUSED) {
                    gc.setStroke(Color.RED);
                    gc.setLineWidth(7);
                    gc.strokeRect(0, 0, bgrWidth, bgrHeight);

                }else if(game.getGameState() == GameState.WON){
                    winScreen.show();

                }else if(game.getGameState() == GameState.LOST){
                    loseScreen.show();
                }else if (game.getGameState() == GameState.MAIN_MENU){
                    mainMenu.show();
                }else if(game.getGameState() == GameState.LEVEL_PAUSE){
                    if (levelIntroStartTime == 0) {
                        levelIntroStartTime = now;
                    }

                    drawLevelPause(gc);

                    if (now - levelIntroStartTime > 2_000_000_000) { // 2 seconds
                        game.setGameState(GameState.PLAYING);
                        levelIntroStartTime = 0;
                    }
                }else if(game.getGameState() == GameState.MENU){
                    menu.show();
                }else if(game.getGameState() == GameState.HIGHSCORE_TABLE){
                    highScoreScene.show();
                }
            }
        };

        scene.addEventHandler(KeyEvent.KEY_PRESSED, event ->{
            if(game.getGameState() != GameState.PLAYING){
                return;
            }
            switch (event.getCode()) {
                case A -> direction.setX(-1);
                case D -> direction.setX(1);
                case SPACE -> direction.setShoot(1);
            }

            if(event.getCode() == KeyCode.ESCAPE){
                logger.info("Paused game");
                game.setGameState(GameState.MENU);
            }

            if(event.getCode() == KeyCode.DIGIT1){
                if(!game.getInventory().getMultipliers().isEmpty()){
                    logger.info("Activating score multiplier");
                    game.activateScoreMultiplier();
                    game.getInventory().useMultiplier();
                }
            }
            if(event.getCode() == KeyCode.DIGIT2){
                if(!game.getInventory().getBombs().isEmpty()){
                    logger.info("Shooting bomb");
                    BombProjectile bomb = new BombProjectile(game.getPlayer().getX() + ImageId.PLAYER.getWidth()/2, game.getPlayer().getY());
                    game.getBombProjectiles().add(bomb);
                    game.getInventory().useBomb();
                }
            }
            if(event.getCode() == KeyCode.P){
                game.saveGameData("data/savedGame.json");
                logger.info("Game saved");
            }
            if(event.getCode() == KeyCode.R){
                game.loadGameData("data/savedGame.json");
                logger.info("Game loaded");
            }
        });

        scene.addEventHandler(KeyEvent.KEY_RELEASED, e -> {
            switch (e.getCode()) {
                case A, D -> direction.setX(0);
                case SPACE -> direction.setShoot(0);
            }
        });


        stage.setTitle("Space Invaders");
        stage.setResizable(false);
        stage.setScene(scene);
        timer.start();
        stage.show();
    }


    private void drawImages(GraphicsContext gc, Image bgrImage, Image playerImage, Image heartImage) {
        gc.clearRect(0, 0, bgrWidth, bgrHeight);
        gc.drawImage(bgrImage, 0, 0, bgrWidth, bgrHeight);
        gc.drawImage(playerImage, game.getPlayer().getX(), game.getPlayer().getY(), ImageId.PLAYER.getWidth(), ImageId.PLAYER.getHeight());

        for(int i = 0; i < game.getPlayer().getHealth(); ++i){
            gc.drawImage(heartImage, 20 + i*(ImageId.HEART.getWidth()/2), 30, ImageId.HEART.getWidth(), ImageId.HEART.getHeight());
        }

        drawPlayerProjectiles(gc);
        game.getPlayerProjectiles().removeIf(Projectile::isOffScreen);

        drawEnemyProjectiles(gc);
        game.getEnemyProjectiles().removeIf(Projectile::isEnemyShotOffScreen);
        game.getStrongEnemyProjectiles().removeIf(Projectile::isEnemyShotOffScreen);
        drawEnemies(gc);

        drawExtraLives(gc);
        game.getExtraLives().removeIf(Powerup::isOffScreen);
        drawScoreMult(gc);
        game.getScoreMultipliers().removeIf(Powerup::isOffScreen);
        drawBombPowerups(gc);
        game.getBombPowerups().removeIf(Powerup::isOffScreen);
        drawBombProjectiles(gc);
        game.getBombProjectiles().removeIf(Powerup::isOffScreen);

        drawScore(gc);

        drawInventory(gc);
    }

    private void loadImages(){
        bgrImage = new Image(getClass().getResourceAsStream("/"+ImageId.BACKGROUND.getFileName()));
        playerImage = new Image(getClass().getResourceAsStream("/"+ImageId.PLAYER.getFileName()));
        heartImage = new Image(getClass().getResourceAsStream("/"+ImageId.HEART.getFileName()));
        basicImg = new Image(getClass().getResourceAsStream("/"+ImageId.BASICENEMY.getFileName()));
        strongImg = new Image(getClass().getResourceAsStream("/"+ImageId.STRONGENEMY.getFileName()));
        tankImg = new Image(getClass().getResourceAsStream("/"+ImageId.TANKENEMY.getFileName()));
        scoreMultImage = new Image(getClass().getResourceAsStream("/"+ImageId.TIMESTWO.getFileName()));
        bombImage = new Image(getClass().getResourceAsStream("/"+ImageId.BOMB.getFileName()));

        enemyImages.put(EnemyType.BASIC, basicImg);
        enemyImages.put(EnemyType.STRONG, strongImg);
        enemyImages.put(EnemyType.TANK, tankImg);
    }

    private void drawPlayerProjectiles(GraphicsContext gc){
        for(Projectile p : game.getPlayerProjectiles()){
            gc.setFill(Color.WHITE);
            gc.fillRect(p.getX(), p.getY(), p.getWidth(), p.getHeight());

        }
    }

    private void drawEnemies(GraphicsContext gc){
        for(Enemy e : game.getEnemies()){
            Image enemyImage = enemyImages.get(e.getType());
            gc.drawImage(enemyImage, e.getX(), e.getY(), e.getImageId().getWidth(), e.getImageId().getHeight());

        }
    }

    private void drawEnemyProjectiles(GraphicsContext gc){
        for(Projectile p : game.getEnemyProjectiles()){
            gc.setFill(Color.WHITE);
            gc.fillRect(p.getX(), p.getY(), p.getWidth(), p.getHeight());

        }
        for(Projectile p : game.getStrongEnemyProjectiles()){
            gc.setFill(Color.WHITE);
            gc.fillRect(p.getX(), p.getY(), p.getWidth(), p.getHeight());
        }
    }

    /*
        Draws score in top left corner of the screen while playing
        When player activates multiplier shows golden border to indicate it's activated
     */
    private void drawScore(GraphicsContext gc){
        gc.setFont(new Font("Arial", 30));
        gc.setFill(Color.WHITE);
        gc.fillText(String.valueOf(game.getScore()), 35, 120);

        if(game.isScoreMultiplierActive()){
            gc.setStroke(Color.GOLD);
            gc.setLineWidth(5);
            gc.strokeRect(0, 0, bgrWidth, bgrHeight);
        }
    }

    /*
        In the middle draws "Level _" based on the level that's starting
     */
    private void drawLevelPause(GraphicsContext gc){
        gc.clearRect(0, 0, bgrWidth, bgrHeight);
        gc.drawImage(bgrImage, 0, 0, bgrWidth, bgrHeight);

        gc.setFont(new Font("Arial", 120));
        gc.setFill(Color.WHITE);
        gc.fillText("LEVEL " + (game.getCurrLevel() + 1), bgrWidth/2-225, bgrHeight/2);
    }


    private void drawExtraLives(GraphicsContext gc){
        for(Powerup l : game.getExtraLives()){
            gc.drawImage(heartImage, l.getX(), l.getY(), ImageId.HEART.getWidth(), ImageId.HEART.getHeight());
        }
    }

    private void drawScoreMult(GraphicsContext gc){
        for(Powerup p : game.getScoreMultipliers()){
            gc.drawImage(scoreMultImage, p.getX(), p.getY(), ImageId.TIMESTWO.getWidth(), ImageId.TIMESTWO.getHeight() );
        }
    }

    /*
        Draws bombs that can drop from enemies and player can pick up
     */
    private void drawBombPowerups(GraphicsContext gc){
        for(Powerup p : game.getBombPowerups()){
            gc.drawImage(bombImage, p.getX(), p.getY(), ImageId.BOMB.getWidth(), ImageId.BOMB.getHeight() );
        }
    }

    private void drawInventory(GraphicsContext gc){
        gc.drawImage(scoreMultImage, 750, -5, ImageId.TIMESTWO.getWidth(), ImageId.TIMESTWO.getHeight());
        gc.drawImage(bombImage, 760, 30, ImageId.BOMB.getWidth(), ImageId.BOMB.getHeight());

        gc.setFont(new Font("Arial", 30));
        gc.setFill(Color.GOLD);
        gc.fillText((game.getInventory().getMultipliers().size()) + "x", 730, 30);

        gc.setFont(new Font("Arial", 30));
        gc.setFill(Color.GREY);
        gc.fillText((game.getInventory().getBombs().size()) + "x", 730, 60);
    }

    /*
        Draws bombs that player had shot
     */
    private void drawBombProjectiles(GraphicsContext gc){
        for(Powerup p : game.getBombProjectiles()){
            gc.drawImage(bombImage, p.getX(), p.getY(), ImageId.BOMB.getWidth(), ImageId.BOMB.getHeight() );
        }
    }

    public static void main(String[] args) {
        boolean enableLogs = true;

        LogConfig.configureLogging(enableLogs);

        launch();
    }
}
