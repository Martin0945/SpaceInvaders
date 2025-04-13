package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import static javafx.application.Platform.exit;


public class SpaceInvadersUI extends Application {
    Player player = new Player(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2,550);
    Game game = new Game(player);
    final double bgrWidth = ImageId.BACKGROUND.getWidth();
    final double bgrHeight = ImageId.BACKGROUND.getHeight();


    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(bgrWidth, bgrHeight);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Image bgrImage = new Image(getClass().getResourceAsStream("/"+ImageId.BACKGROUND.getFileName()));
        Image playerImage = new Image(getClass().getResourceAsStream("/"+ImageId.PLAYER.getFileName()));
        Image heartImage = new Image(getClass().getResourceAsStream("/"+ImageId.HEART.getFileName()));
        Image bossImage = new Image(getClass().getResourceAsStream("/"+ImageId.BOSS.getFileName()));

        double bossCenterX = (bgrWidth/2 - ImageId.BOSS.getWidth()/2);
        double bossCenterY = (bgrHeight/2 - ImageId.BOSS.getHeight()/2);

        AnimationTimer timer = new AnimationTimer() {
            public void handle(long now) {
                drawImages(gc, bgrImage, playerImage, bossImage, bossCenterX, bossCenterY, heartImage);
            }
        };

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);

        scene.addEventHandler(KeyEvent.KEY_PRESSED, event ->{
            if(event.getCode() == KeyCode.A){
                player.moveLeft();
            }
            if(event.getCode() == KeyCode.D){
                player.moveRight();
            }
            if(event.getCode() == KeyCode.ESCAPE){
                System.out.println("Exiting game after pressing ESCAPE");
                exit();
            }
            if(event.getCode() == KeyCode.SHIFT){
                player.loseLife();
            }
            if(event.getCode() == KeyCode.SPACE){
                game.getProjectiles().add(game.getPlayer().shoot());
            }
        });


        stage.setTitle("Space Invaders");
        stage.setResizable(false);
        stage.setScene(scene);
        timer.start();
        stage.show();
    }

    private void drawImages(GraphicsContext gc, Image bgrImage, Image playerImage, Image bossImage, double bossCenterX, double bossCenterY, Image heartImage) {
        gc.clearRect(0, 0, bgrWidth, bgrHeight);
        gc.drawImage(bgrImage, 0, 0, bgrWidth, bgrHeight);
        gc.drawImage(playerImage, player.getX(), player.getY(), ImageId.PLAYER.getWidth(), ImageId.PLAYER.getHeight());
        gc.drawImage(bossImage, bossCenterX, bossCenterY, ImageId.BOSS.getWidth(), ImageId.BOSS.getHeight());

        for(int i = 0; i < player.getHealth(); ++i){
            gc.drawImage(heartImage, 20 + i*6, 40, ImageId.HEART.getWidth(), ImageId.HEART.getHeight());
        }

        for(Projectile p : game.getProjectiles()){
            p.update();
            gc.setFill(Color.WHITE);
            gc.fillRect(p.getX(), p.getY(), p.getWidth(), p.getHeight());
        }
        game.getProjectiles().removeIf(Projectile::isOffScrean);
    }

    public static void main(String[] args) {
        launch();
    }
}