package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;

/*
************TODO*************
     * add level editor - load from file **hardest**
     * add boss level - **only if time**
 */

public class Game {
    private static final Logger logger = Logger.getLogger(Game.class.getName());

    private List<LevelConfig> levels;
    private int currLevel;

    private List<Projectile> playerProjectiles;
    private List<Projectile> enemyProjectiles;
    private List<Projectile> strongEnemyProjectiles;
    private List<Powerup> extraLives;
    private List<Powerup> scoreMultipliers;
    private List<Powerup> bombPowerups;
    private List<BombProjectile> bombProjectiles;

    private int score;
    private boolean scoreMultiplierActive = false;
    private long multiplierActivatedAt = 0;
    private final long multiplierDuration = 4000; // 4 seconds


    private GameState gameState;
    Player player;
    Inventory inventory;
    HighscoreManager highscoreManager = new HighscoreManager();

    private List<Enemy> enemies;
    private int basicCount;
    private int strongCount;
    private int tankCount;
    private double enemyMoveSpeed = 1;
    private boolean movingRightB = false;
    private boolean movingRightS = true;
    private boolean movingRightT = false;

    private double powerupSpeed = 2;
    private double bombShotSpeed = 2;

    private static final Random random = new Random();

    private double dropChanceB = 0.04;
    private double dropChanceS = 0.10;
    private double dropChanceT = 0.08;

    private boolean fromWinMenu = false;

    public void start() {
        setLevels();
        player = new Player(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2,550);
        inventory = new Inventory();
        highscoreManager.makeFile();
        gameState = GameState.LEVEL_PAUSE;
        playerProjectiles = new ArrayList<>();
        enemyProjectiles = new ArrayList<>();
        strongEnemyProjectiles = new ArrayList<>();
        extraLives = new ArrayList<>();
        scoreMultipliers = new ArrayList<>();
        bombPowerups = new ArrayList<>();
        bombProjectiles = new ArrayList<>();

        score = 0;
        spawnEnemies();

    }

    public void update() {
        if (scoreMultiplierActive && System.currentTimeMillis() - multiplierActivatedAt > multiplierDuration) {
            scoreMultiplierActive = false;
        }

        moveEnemies();
        checkEnemyCollisions();
        enemiesShoot();
        checkPlayerCollisions();
        if(!bombProjectiles.isEmpty()){
            updateBombProjectiles();
        }

        for(Powerup p : extraLives){
            p.update(powerupSpeed);
        }
        for(Powerup p : scoreMultipliers){
            p.update(powerupSpeed);
        }
        for(Powerup p : bombPowerups){
            p.update(powerupSpeed);
        }

        if(isWon()){
            if(currLevel < levels.size()-1){
                setGameState(GameState.LEVEL_PAUSE);
                setNextLevel();
                logger.info("Level won, next level");
            }else{
                score += player.getHealth() * 500;
                highscoreManager.updateHighScores(score);
                setGameState(GameState.WON);
                logger.info("Game won");
            }
        }
        if(isLost()){
            setGameState(GameState.LOST);
            logger.info("Game lost");
        }
    }

    private void setNextLevel() {
        playerProjectiles.clear();
        enemyProjectiles.clear();
        strongEnemyProjectiles.clear();
        int multiplier;
        if(scoreMultiplierActive){
            multiplier = 2;
        }else{
            multiplier = 1;
        }
        score += player.getHealth() * 500 * multiplier;
        player.setX(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2);
        player.setY(550);

        currLevel++;
        spawnEnemies();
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
        dropPowerups(eneToRemove);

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
        List <Powerup> heartToRemove = new ArrayList<>();
        List <Powerup> multToRemove = new ArrayList<>();
        List <Powerup> bombToRemove = new ArrayList<>();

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

        for(Powerup p : extraLives){
            if(p.getBoundingBox().intersects(player.getBoundingBox())){
                heartToRemove.add(p);
                logger.fine("Removed " + heartToRemove.size() + " extra lives");
                break;
            }
        }

        for (Powerup p : scoreMultipliers){
            if(p.getBoundingBox().intersects(player.getBoundingBox())){
                multToRemove.add(p);
                inventory.addMult(p);
                logger.fine("Removed " + multToRemove.size() + " score multipliers");
            }
        }

        for (Powerup p : bombPowerups){
            if(p.getBoundingBox().intersects(player.getBoundingBox())){
                bombToRemove.add(p);
                inventory.addBomb(p);
                logger.fine("Removed " + bombToRemove.size() + " bombs");
            }
        }

        if(!projToRemove.isEmpty()){
            player.takeDamage(1);
        }

        if(!heartToRemove.isEmpty()){
            player.addLife();
            logger.fine("Added 1 life");
        }



        extraLives.removeAll(heartToRemove);
        scoreMultipliers.removeAll(multToRemove);
        bombPowerups.removeAll(bombToRemove);
        enemyProjectiles.removeAll(projToRemove);
        strongEnemyProjectiles.removeAll(projToRemove);
    }

    private void calculateScore(List<Enemy> enemyToCalc){
        int multiplier;
        if(scoreMultiplierActive) {
            multiplier = 2;
        }else{
            multiplier = 1;
        }
        for (Enemy e : enemyToCalc){
            if(e.getType().equals(EnemyType.BASIC)){
                score += 100*multiplier;
            }else if(e.getType().equals(EnemyType.STRONG)){
                score += 200*multiplier;
            }else{
                score += 300*multiplier;
            }
        }
    }

    public void activateScoreMultiplier(){
        scoreMultiplierActive = true;
        multiplierActivatedAt = System.currentTimeMillis();
    }

    private boolean isWon(){
        return (player.getHealth() > 0 && enemies.isEmpty());
    }

    private boolean isLost(){
        return(player.getHealth() <= 0);
    }

    private void dropPowerups(List <Enemy> enemies){
        for (Enemy e : enemies){
            if(e.getType().equals(EnemyType.BASIC)){
                dropRandom(e, dropChanceB);
            }else if(e.getType().equals(EnemyType.STRONG)){
                dropRandom(e, dropChanceS);
            }else{
                dropRandom(e, dropChanceT);
            }
        }
    }

    private void dropRandom(Enemy e, double dropChance){
        if(random.nextDouble() < dropChance) {
            extraLives.add(new ExtraLife(e.getX(), e.getY()));
        }
        if(random.nextDouble() < dropChance){
            scoreMultipliers.add(new ScoreMultiplier(e.getX(), e.getY()));
        }
        if(random.nextDouble() < dropChance){
            bombPowerups.add(new BombProjectile(e.getX(), e.getY()));
        }
    }

    private void updateBombProjectiles() {
        List<BombProjectile> toRemove = new ArrayList<>();
        List<Enemy> eneToRemove = new ArrayList<>();

        for (BombProjectile bomb : bombProjectiles) {
            bomb.updateShot(bombShotSpeed);

            for (Enemy e : enemies) {
                if (bomb.getBoundingBox().intersects(e.getBoundingBox())) {
                    for (Enemy other : enemies) {
                        if (bomb.isInExplosionRange(other)) {
                            other.takeDamage(3);
                            if (other.getHealth() <= 0 && !eneToRemove.contains(other)) {
                                eneToRemove.add(other);
                            }
                        }
                    }

                    toRemove.add(bomb);
                    break;
                }
            }
        }

        bombProjectiles.removeAll(toRemove);
        enemies.removeAll(eneToRemove);
    }



    private void setLevels(){
        levels = new ArrayList<>();
        levels.add(new LevelConfig(20,0,0));
        levels.add(new LevelConfig(20,10,0));
        levels.add(new LevelConfig(15,15,10));
        currLevel = 0;
    }

    public void fromWinMenu() {
        fromWinMenu = !fromWinMenu;
    }
    public boolean isFromWinMenu() {
        return fromWinMenu;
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

    public int getScore() {
        return score;
    }

    public int getCurrLevel() {
        return currLevel;
    }

    public List<Powerup> getExtraLives() {
        return extraLives;
    }

    public List<Powerup> getScoreMultipliers() {
        return scoreMultipliers;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public boolean isScoreMultiplierActive() {
        return scoreMultiplierActive;
    }

    public List<Powerup> getBombPowerups() {
        return bombPowerups;
    }

    public List<BombProjectile> getBombProjectiles() {
        return bombProjectiles;
    }

    public HighscoreManager getHighscoreManager() {
        return highscoreManager;
    }
}

