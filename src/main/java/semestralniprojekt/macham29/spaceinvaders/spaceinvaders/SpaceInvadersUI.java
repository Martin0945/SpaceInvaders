package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import java.util.logging.Logger;

import static javafx.application.Platform.exit;


public class SpaceInvadersUI extends Application {
    private static final Logger logger = Logger.getLogger(Player.class.getName());

    Game game = new Game();
    Player player;

    final double bgrWidth = ImageId.BACKGROUND.getWidth();
    final double bgrHeight = ImageId.BACKGROUND.getHeight();


    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(bgrWidth, bgrHeight);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Image bgrImage = new Image(getClass().getResourceAsStream("/"+ImageId.BACKGROUND.getFileName()));
        Image playerImage = new Image(getClass().getResourceAsStream("/"+ImageId.PLAYER.getFileName()));
        Image heartImage = new Image(getClass().getResourceAsStream("/"+ImageId.HEART.getFileName()));
        Image basicImg = new Image(getClass().getResourceAsStream("/"+ImageId.BASICENEMY.getFileName()));
        Image strongImg = new Image(getClass().getResourceAsStream("/"+ImageId.STRONGENEMY.getFileName()));
        Image tankImg = new Image(getClass().getResourceAsStream("/"+ImageId.TANKENEMY.getFileName()));
        Image bossImage = new Image(getClass().getResourceAsStream("/"+ImageId.BOSS.getFileName()));


        game.start();
        player = game.getPlayer();

        AnimationTimer timer = new AnimationTimer() {
            public void handle(long now) {
                if(game.getGameState() != GameState.PAUSED) {
                    drawImages(gc, bgrImage, playerImage, heartImage, basicImg);

                }else if (game.getGameState() == GameState.PAUSED) {
                    gc.setStroke(Color.RED);
                    gc.setLineWidth(7);
                    gc.strokeRect(0, 0, bgrWidth, bgrHeight);
                }
            }
        };

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);

        scene.addEventHandler(KeyEvent.KEY_PRESSED, event ->{
            if(event.getCode() == KeyCode.P){
                if(game.getGameState() != GameState.PAUSED) {
                    logger.info("Game is paused");
                    game.setGameState(GameState.PAUSED);
                }else{
                    game.setGameState(GameState.PLAYING);
                    logger.info("Game is unpaused");
                }
            }
            if(game.getGameState() != GameState.PLAYING){
                return;
            }
            if(event.getCode() == KeyCode.A){
                player.moveLeft();
            }
            if(event.getCode() == KeyCode.D){
                player.moveRight();
            }
            if(event.getCode() == KeyCode.ESCAPE){
                logger.info("Game exited after pressing ESCAPE");
                exit();
            }
            if(event.getCode() == KeyCode.SHIFT){ //just for now, to test
                player.loseLife();
            }
            if(event.getCode() == KeyCode.SPACE){
                game.getProjectiles().add(player.shoot());
            }
        });


        stage.setTitle("Space Invaders");
        stage.setResizable(false);
        stage.setScene(scene);
        timer.start();
        stage.show();
    }

    private void drawImages(GraphicsContext gc, Image bgrImage, Image playerImage, Image heartImage, Image basicImage) {
        gc.clearRect(0, 0, bgrWidth, bgrHeight);
        gc.drawImage(bgrImage, 0, 0, bgrWidth, bgrHeight);
        gc.drawImage(playerImage, player.getX(), player.getY(), ImageId.PLAYER.getWidth(), ImageId.PLAYER.getHeight());

        for(int i = 0; i < player.getHealth(); ++i){
            gc.drawImage(heartImage, 20 + i*6, 30, ImageId.HEART.getWidth(), ImageId.HEART.getHeight());
        }

        for(Projectile p : game.getProjectiles()){
            p.update();
            gc.setFill(Color.WHITE);
            gc.fillRect(p.getX(), p.getY(), p.getWidth(), p.getHeight());
        }
        game.getProjectiles().removeIf(Projectile::isOffScrean);

        for(Enemy e : game.getEnemies()){
            String enemyType = e.getType().toString();
            if(enemyType.equals("BASIC")){
                gc.drawImage(basicImage, e.getX(), e.getY(), e.getImageId().getWidth(), e.getImageId().getHeight());
            }else if(...)
        }
    }

    public static void main(String[] args) {
        launch();
    }
}