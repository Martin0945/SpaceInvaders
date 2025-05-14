package semestralniprojekt.macham29.spaceinvaders.spaceinvaders;

import com.fasterxml.jackson.databind.ObjectMapper;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.configs.*;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies.*;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.EnemyType;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.GameState;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;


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

    private GameState gameState;
    private Player player;
    private Inventory inventory;
    private final HighscoreManager highscoreManager = new HighscoreManager();
    private final GameConfig config;

    private List<Enemy> enemies;

    private double score;
    private boolean scoreMultiplierActive = false;
    private long multiplierActivatedAt = 0;
    private final long multiplierDuration;
    private final double pointsMultiplier;

    private final double basicPoints;
    private final double strongPoints;
    private final double tankPoints;

    private final int basicHealth;
    private final int strongHealth;
    private final int tankHealth;
    private final double enemyMoveSpeed;
    private final int enemyProjectileDMG;

    private final double playerSpeed;
    private final int playerProjectileDMG;
    private final int bombDamage;
    private long lastShotTime = 0;
    private final long playerShotCD = 250;

    private boolean movingRightB = false;
    private boolean movingRightS = true;
    private boolean movingRightT = false;

    private final double powerupSpeed;
    private final double bombShotSpeed;

    private static final Random random = new Random();

    private final double dropChanceB;
    private final double dropChanceS;
    private final double dropChanceT;

    private boolean fromWinMenu = false;
    private boolean loaded = false;

    public Game() {
        this.config = ConfigLoader.load("data/config.json");

        this.dropChanceB = config.dropChances.getBasic();
        this.dropChanceS = config.dropChances.getStrong();
        this.dropChanceT = config.dropChances.getTank();

        this.enemyMoveSpeed = config.getEnemyMoveSpeed();
        this.playerSpeed = config.getPlayerSpeed();
        this.powerupSpeed = config.getPowerupSpeed();
        this.bombShotSpeed = config.getBombShotSpeed();

        this.pointsMultiplier = config.getPointsMultiplier();
        this.multiplierDuration = config.getMultiplierDuration();

        this.basicPoints = config.getBasicPoints();
        this.strongPoints = config.getStrongPoints();
        this.tankPoints = config.getTankPoints();
        this.enemyProjectileDMG = config.getEnemyProjectileDMG();

        this.basicHealth = config.getBasicHealth();
        this.strongHealth = config.getStrongHealth();
        this.tankHealth = config.getTankHealth();

        this.playerProjectileDMG = config.getPlayerProjectileDMG();
        this.bombDamage = config.getBombDamage();
    }

    /*
        Set-ups new game, resets everything
     */
    public void start() {
        logger.info("Starting game");
        setLevels();
        player = new Player(ImageId.BACKGROUND.getWidth()/2 - ImageId.PLAYER.getWidth()/2,550, playerSpeed);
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
        enemies = new ArrayList<>();

        if(!loaded) {
            score = 0;
            spawnEnemies();
        }
    }


    public void update(Direction direction) {
        if (scoreMultiplierActive && System.currentTimeMillis() - multiplierActivatedAt > multiplierDuration) {
            scoreMultiplierActive = false;
        }

        moveEnemies();
        checkEnemyHealth();
        checkEnemyCollisions();
        enemiesShoot();

        updateMove(direction.getX(), direction.getShoot());

        checkPlayerCollisions();
        if(!bombProjectiles.isEmpty()){
            updateBombProjectiles();
        }

        for(Projectile p : playerProjectiles){
            p.update();
        }
        for(Projectile p : enemyProjectiles){
            p.updateEnemy();
        }
        for(Projectile p : strongEnemyProjectiles) {
            if (p instanceof LeftShot) {
                ((LeftShot) p).shootLeft();
            } else if (p instanceof RightShot) {
                ((RightShot) p).shootRight();
            } else {
                p.updateEnemy();
            }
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

    public void saveGameData(String filename) {
        GameData gameData = new GameData();
        ArrayList <Enemy> basicEnemies = new ArrayList<>();
        ArrayList <Enemy> strongEnemies = new ArrayList<>();
        ArrayList <Enemy> tankEnemies = new ArrayList<>();
        ArrayList <Double> basicEnemiesX = new ArrayList<>();
        ArrayList <Double> strongEnemiesX = new ArrayList<>();
        ArrayList <Double> tankEnemiesX = new ArrayList<>();
        ArrayList <Double> basicEnemiesY = new ArrayList<>();
        ArrayList <Double> strongEnemiesY = new ArrayList<>();
        ArrayList <Double> tankEnemiesY = new ArrayList<>();

        for(Enemy e : enemies){
            if (e instanceof BasicEnemy){
                basicEnemies.add(e);
                basicEnemiesX.add(e.getX());
                basicEnemiesY.add(e.getY());
            } else if(e instanceof StrongEnemy){
                strongEnemies.add(e);
                strongEnemiesX.add(e.getX());
                strongEnemiesY.add(e.getY());
            } else if (e instanceof  TankEnemy){
                tankEnemies.add(e);
                tankEnemiesX.add(e.getX());
                tankEnemiesY.add(e.getY());
            }
        }

        gameData.setScore(score);
        gameData.setPlayerX(player.getX());
        gameData.setPlayerY(player.getY());
        gameData.setLives(player.getHealth());

        gameData.setLevel(currLevel);
        gameData.setNumMultipliers(inventory.getMultipliers().size());
        gameData.setNumBombs(inventory.getBombs().size());

        gameData.setNumBasicEnemies(basicEnemies.size());
        gameData.setNumStrongEnemies(strongEnemies.size());
        gameData.setNumTankEnemies(tankEnemies.size());

        gameData.setBasicEnemyX(basicEnemiesX);
        gameData.setBasicEnemyY(basicEnemiesY);
        gameData.setStrongEnemyX(strongEnemiesX);
        gameData.setStrongEnemyY(strongEnemiesY);
        gameData.setTankEnemyX(tankEnemiesX);
        gameData.setTankEnemyY(tankEnemiesY);

        ObjectMapper mapper = new ObjectMapper();
        try {
            mapper.writeValue(new File(filename), gameData);
        } catch (IOException e) {
            logger.warning("Problem saving game: " + e.getMessage());
        }
    }

    public void loadGameData(String filename) {
        loaded = true;
        start();
        loaded = false;
        ObjectMapper mapper = new ObjectMapper();
        try {
            GameData gameData = mapper.readValue(new File(filename), GameData.class);
            score = gameData.getScore();
            player.setX(gameData.getPlayerX());
            player.setY(gameData.getPlayerY());
            player.setHealth(gameData.getLives());
            currLevel = gameData.getLevel();
            for(int i = 0; i < gameData.getNumMultipliers(); i++){
                inventory.addMult(new ScoreMultiplier(0,0));
            }
            for(int i = 0; i < gameData.getNumBombs(); i++){
                inventory.addBomb(new BombProjectile(0,0));
            }

            for (int i = 0; i < gameData.getBasicEnemyX().size(); i++) {
                enemies.add(new BasicEnemy(gameData.getBasicEnemyX().get(i), gameData.getBasicEnemyY().get(i), basicHealth, System.currentTimeMillis()));
            }
            for (int i = 0; i < gameData.getStrongEnemyX().size(); i++) {
                enemies.add(new StrongEnemy(gameData.getStrongEnemyX().get(i), gameData.getStrongEnemyY().get(i), strongHealth, System.currentTimeMillis()));
            }
            for (int i = 0; i < gameData.getTankEnemyX().size(); i++) {
                enemies.add(new TankEnemy(gameData.getTankEnemyX().get(i), gameData.getTankEnemyY().get(i), tankHealth, System.currentTimeMillis()));
            }
        } catch (IOException e) {
            logger.warning("Problem loading game: " + e.getMessage());
        }

    }

    private void updateMove(int x, int shoot){
        playerMove(x);
        playerShoot(shoot);
    }

    private void playerMove(int x){
        if(x < 0){
            player.moveLeft();
        }else if(x > 0){
            player.moveRight();
        }
    }

    private void playerShoot(int shoot) {
        long currentTime = System.currentTimeMillis();
        if (shoot > 0 && currentTime - lastShotTime >= playerShotCD) {
            getPlayerProjectiles().add(player.shoot());
            lastShotTime = currentTime;
        }
    }

    private void checkEnemyHealth() {
        List<Enemy> toRemove = new ArrayList<>();
        for(Enemy e : enemies){
            if(e.getHealth() <= 0){
                toRemove.add(e);
            }
        }
        enemies.removeAll(toRemove);
    }

    private void setNextLevel() {
        playerProjectiles.clear();
        enemyProjectiles.clear();
        strongEnemyProjectiles.clear();
        double multiplier;
        if(scoreMultiplierActive){
            multiplier = pointsMultiplier;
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
        LevelConfig currLevelConfig = levels.get(currLevel);
        int basicCount = currLevelConfig.getBasicCount();
        int strongCount = currLevelConfig.getStrongCount();
        int tankCount = currLevelConfig.getTankCount();

        int offset = 0;

        for (int i = 0; i < basicCount; i++) {
            if(i < 10){
                enemies.add(new BasicEnemy(100+i*(ImageId.BASICENEMY.getWidth()+10),100,basicHealth, System.currentTimeMillis()));
            }else if (i < 20){
                enemies.add(new BasicEnemy(100+offset*(ImageId.BASICENEMY.getWidth()+10),120+ImageId.BASICENEMY.getHeight(),basicHealth, System.currentTimeMillis()));
                offset++;
            }else{
                break;
            }
        }
        offset = 0;
        for (int i = 0; i < strongCount; i++) {
            if(i < 10){
                enemies.add(new StrongEnemy(100+i*(ImageId.STRONGENEMY.getWidth()+10),140+2*ImageId.BASICENEMY.getHeight(),strongHealth, System.currentTimeMillis()));
            }else if (i < 20){
                enemies.add(new StrongEnemy(100+offset*(ImageId.STRONGENEMY.getWidth()+10),160+3*ImageId.BASICENEMY.getHeight(),strongHealth, System.currentTimeMillis()));
                offset++;
            }else{
                break;
            }
        }
        offset=0;
        for (int i = 0; i < tankCount; i++) {
            if(i < 10){
                enemies.add(new TankEnemy(100+i*(ImageId.TANKENEMY.getWidth()+10),120+enemies.get(basicCount).getY(),tankHealth, System.currentTimeMillis()));
            }else if (i < 20){
                enemies.add(new TankEnemy(100+offset*(ImageId.TANKENEMY.getWidth()+10),140+ImageId.TANKENEMY.getHeight()+enemies.get(basicCount).getY(),tankHealth, System.currentTimeMillis()));
                offset++;
            }else{
                break;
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
                    e.takeDamage(playerProjectileDMG);
                    projToRemove.add(p);

                    if(e.getHealth() <= 0){
                        eneToRemove.add(e);
                    }
                    break;
                }
            }
        }
        playerProjectiles.removeAll(projToRemove);

        calculateScore(eneToRemove);
        dropPowerups(eneToRemove);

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
                break;
            }
        }
        for(Projectile p : strongEnemyProjectiles){
            if (p.getBoundingBox().intersects(player.getBoundingBox())){
                projToRemove.add(p);
                break;
            }
        }

        for(Powerup p : extraLives){
            if(p.getBoundingBox().intersects(player.getBoundingBox())){
                heartToRemove.add(p);
                break;
            }
        }

        for (Powerup p : scoreMultipliers){
            if(p.getBoundingBox().intersects(player.getBoundingBox())){
                multToRemove.add(p);
                logger.info("Added double score into inventory");
                inventory.addMult(p);
            }
        }

        for (Powerup p : bombPowerups){
            if(p.getBoundingBox().intersects(player.getBoundingBox())){
                bombToRemove.add(p);
                logger.info("Added bomb into inventory");
                inventory.addBomb(p);
            }
        }

        if(!projToRemove.isEmpty()){
            player.takeDamage(enemyProjectileDMG);
            logger.info("Player got hit");
        }

        if(!heartToRemove.isEmpty()){
            player.addLife();
            logger.info("Added 1 life");
        }

        extraLives.removeAll(heartToRemove);
        scoreMultipliers.removeAll(multToRemove);
        bombPowerups.removeAll(bombToRemove);
        enemyProjectiles.removeAll(projToRemove);
        strongEnemyProjectiles.removeAll(projToRemove);
    }

    private void calculateScore(List<Enemy> enemyToCalc){
        double multiplier;
        if(scoreMultiplierActive) {
            multiplier = pointsMultiplier;
        }else{
            multiplier = 1;
        }
        for (Enemy e : enemyToCalc){
            if(e.getType().equals(EnemyType.BASIC)){
                score += basicPoints*multiplier;
            }else if(e.getType().equals(EnemyType.STRONG)){
                score += strongPoints*multiplier;
            }else{
                score += tankPoints*multiplier;
            }
        }
    }

    /*
        Activates double points and starts a timer
     */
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
                            other.takeDamage(bombDamage);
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

    private void setLevels() {
        levels = new ArrayList<>();
        for (LevelConfig l : config.getLevels()) {
            levels.add(new LevelConfig(l.getBasicCount(), l.getStrongCount(), l.getTankCount()));
        }
        currLevel = 0;
    }

    /*
        Is used to determine from where the highscore table was open
     */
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

    public double getScore() {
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

