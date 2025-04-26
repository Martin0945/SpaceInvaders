package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Game {
    private static final Logger logger = Logger.getLogger(Game.class.getName());

    private List<LevelConfig> levels;
    private int currLevel;

    private List<Projectile> playerProjectiles;
    private List<Projectile> enemyProjectiles;
    private List<Projectile> strongEnemyProjectiles;
    private double score;
    private GameState gameState;
    Player player;

    private List<Enemy> enemies;
    private int basicCount = 3;
    private int strongCount = 2;
    private int tankCount = 1;
    private double enemyMoveSpeed = 1;
    private boolean movingRightB = false;
    private boolean movingRightS = true;
    private boolean movingRightT = false;

    public void start() {
        setLevels();
        player = new Player(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2,550);
        //gameState = GameState.PLAYING;
        playerProjectiles = new ArrayList<>();
        enemyProjectiles = new ArrayList<>();
        strongEnemyProjectiles = new ArrayList<>();
        score = 0;
        spawnEnemies();
    }

    public void update() {
        moveEnemies();
        checkEnemyCollisions();
        enemiesShoot();
        checkPlayerCollisions();
        if(isWon()){
            if(currLevel < levels.size()-1){
                setGameState(GameState.LEVEL_PAUSE);

                playerProjectiles.clear();
                enemyProjectiles.clear();
                strongEnemyProjectiles.clear();
                score += player.getHealth() * 500;
                player.setX(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2);
                player.setY(550);

                currLevel++;
                spawnEnemies();
                logger.info("Level won, next level");
            }else{
                setGameState(GameState.WON);
                logger.info("Game won");
            }
        }
        if(isLost()){
            setGameState(GameState.LOST);
            logger.info("Game lost");
        }
    }

    private void spawnEnemies() {
        enemies = new ArrayList<>();



        LevelConfig currLevelConfig = levels.get(currLevel);
        basicCount = currLevelConfig.getBasicCount();
        strongCount = currLevelConfig.getStrongCount();
        tankCount = currLevelConfig.getTankCount();

        int offset = 0;

        for (int i = 0; i < basicCount; i++) {
            if(i < 10){
                enemies.add(new BasicEnemy(100+i*(ImageId.BASICENEMY.getWidth()+10),100,1, System.currentTimeMillis()));
            }else if (i < 20){
                enemies.add(new BasicEnemy(100+offset*(ImageId.BASICENEMY.getWidth()+10),120+ImageId.BASICENEMY.getHeight(),1, System.currentTimeMillis()));
                offset++;
            }
        }
        offset = 0;
        for (int i = 0; i < strongCount; i++) {
            if(i < 10){
                enemies.add(new StrongEnemy(100+i*(ImageId.STRONGENEMY.getWidth()+10),140+2*ImageId.BASICENEMY.getHeight(),1, System.currentTimeMillis()));
            }else if (i < 20){
                enemies.add(new StrongEnemy(100+offset*(ImageId.STRONGENEMY.getWidth()+10),160+3*ImageId.BASICENEMY.getHeight(),1, System.currentTimeMillis()));
                offset++;
            }
        }
        offset=0;
        for (int i = 0; i < tankCount; i++) {
            if(i < 10){
                enemies.add(new TankEnemy(100+i*(ImageId.TANKENEMY.getWidth()+10),120+enemies.get(basicCount).getY(),3, System.currentTimeMillis()));
            }else if (i < 20){
                enemies.add(new TankEnemy(100+offset*(ImageId.TANKENEMY.getWidth()+10),140+ImageId.TANKENEMY.getHeight()+enemies.get(basicCount).getY(),3, System.currentTimeMillis()));
                offset++;
            }
        }
    }

    private void moveEnemies() {
        List <Enemy> basicEnemies = enemies.stream().filter(e-> e.getType() == EnemyType.BASIC).toList();
        List <Enemy> strongEnemies = enemies.stream().filter(e-> e.getType() == EnemyType.STRONG).toList();
        List <Enemy> tankEnemies = enemies.stream().filter(e-> e.getType() == EnemyType.TANK).toList();

        double rightBorderB = ImageId.BACKGROUND.getWidth() - ImageId.BASICENEMY.getWidth();
        double rightBorderS = ImageId.BACKGROUND.getWidth() - ImageId.STRONGENEMY.getWidth();
        double rightBorderT = ImageId.BACKGROUND.getWidth() - ImageId.TANKENEMY.getWidth();


        //Basic enemy movement
        double minXB = basicEnemies.stream().mapToDouble(Enemy::getX).min().orElse(0);
        double maxXB = basicEnemies.stream().mapToDouble(Enemy::getX).max().orElse(0);

        if (minXB <= 0) movingRightB = true;
        else if(maxXB >= rightBorderB) movingRightB = false;

        for(Enemy e: basicEnemies){
            e.move(enemyMoveSpeed, movingRightB);
        }

        //Strong enemy movement
        double minXS = strongEnemies.stream().mapToDouble(Enemy::getX).min().orElse(0);
        double maxXS = strongEnemies.stream().mapToDouble(Enemy::getX).max().orElse(0);

        if (minXS <= 0) movingRightS = true;
        else if(maxXS >= rightBorderS) movingRightS = false;

        for(Enemy e: strongEnemies){
            e.move(enemyMoveSpeed, movingRightS);
        }

        //Tank enemy movement
        double minXT = tankEnemies.stream().mapToDouble(Enemy::getX).min().orElse(0);
        double maxXT = tankEnemies.stream().mapToDouble(Enemy::getX).max().orElse(0);

        if (minXT <= 0) movingRightT = true;
        else if(maxXT >= rightBorderT) movingRightT = false;

        for(Enemy e: tankEnemies){
            e.move(enemyMoveSpeed, movingRightT);
        }
    }

    private void checkEnemyCollisions(){
        List <Projectile> projToRemove = new ArrayList<>();
        List <Enemy> eneToRemove = new ArrayList<>();

        for(Projectile p : playerProjectiles){
            for(Enemy e : enemies){
                if (p.getBoundingBox().intersects(e.getBoundingBox())){
                    e.takeDamage(1);
                    projToRemove.add(p);

                    if(e.getHealth() <= 0){
                        eneToRemove.add(e);
                    }

                    logger.fine("Removed " + projToRemove.size() + " playerProjectiles and "
                            + eneToRemove.size() + " enemies");
                    break;
                }
            }
        }
        playerProjectiles.removeAll(projToRemove);

        calculateScore(eneToRemove);

        if(!eneToRemove.isEmpty()) logger.fine("Removed " + eneToRemove.size() + " enemies");
        enemies.removeAll(eneToRemove);
    }

    private void enemiesShoot(){
        for(Enemy e: enemies){
            Projectile p = null;
            List <Projectile> strongShots = new ArrayList<>();

            if(e instanceof StrongEnemy){
                strongShots = ((StrongEnemy) e).shootStrong();
            }else{
                p = e.shoot();
            }

            if(p!=null) enemyProjectiles.add(p);
            if(strongShots != null)strongEnemyProjectiles.addAll(strongShots);
        }
    }

    private void checkPlayerCollisions(){
        List <Projectile> projToRemove = new ArrayList<>();

        for(Projectile p : enemyProjectiles){
            if (p.getBoundingBox().intersects(player.getBoundingBox())){
                projToRemove.add(p);
                logger.fine("Removed " + projToRemove.size() + " enemyProjectiles and players health");
                break;
            }
        }
        for(Projectile p : strongEnemyProjectiles){
            if (p.getBoundingBox().intersects(player.getBoundingBox())){
                projToRemove.add(p);
                logger.fine("Removed " + projToRemove.size() + " enemyProjectiles and players health");
                break;
            }
        }

        if(!projToRemove.isEmpty()){
            player.takeDamage(1);
        }

        enemyProjectiles.removeAll(projToRemove);
        strongEnemyProjectiles.removeAll(projToRemove);
    }

    private void calculateScore(List<Enemy> enemyToCalc){
        for (Enemy e : enemyToCalc){
            if(e.getType().equals(EnemyType.BASIC)){
                score += 100;
            }else if(e.getType().equals(EnemyType.STRONG)){
                score += 200;
            }else{
                score += 300;
            }
        }
    }

    private boolean isWon(){
        if(player.getHealth() > 0 && enemies.isEmpty()){
            return true;
        }else{
            return false;
        }
    }

    private boolean isLost(){
        if(player.getHealth() <= 0){
            return true;
        }
        return false;
    }

    private void setLevels(){
        levels = new ArrayList<>();
        levels.add(new LevelConfig(20,0,0));
        levels.add(new LevelConfig(20,10,0));
        levels.add(new LevelConfig(20,15,10));
        currLevel = 0;
    }

    public Player getPlayer() { return player; }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public List<Projectile> getPlayerProjectiles() {
        return playerProjectiles;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<Projectile> getEnemyProjectiles() {
        return enemyProjectiles;
    }

    public List<Projectile> getStrongEnemyProjectiles() {
        return strongEnemyProjectiles;
    }

    public double getScore() {
        return score;
    }

    public int getCurrLevel() {
        return currLevel;
    }
}

