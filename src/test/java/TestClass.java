import javafx.geometry.BoundingBox;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies.BasicEnemy;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enemies.Enemy;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.enumerates.ImageId;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Player;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.player.Projectile;

public class TestClass {

    @Test
    void testProjectileHitsBasicEnemy() {
        Projectile projectile = new Projectile(100,100,0);
        Enemy enemy = new BasicEnemy(100,100,1, System.currentTimeMillis());

        BoundingBox projectileBox = projectile.getBoundingBox();
        BoundingBox enemyBox = enemy.getBoundingBox();

        assertTrue(projectileBox.intersects(enemyBox), "Projectiles should hit enemy");
    }

    @Test
    void testProjectileMissesEnemy() {
        Projectile projectile = new Projectile(100,20,0);
        Enemy enemy = new BasicEnemy(100,100,1, System.currentTimeMillis());

        BoundingBox projectileBox = projectile.getBoundingBox();
        BoundingBox enemyBox = enemy.getBoundingBox();

        assertFalse(projectileBox.intersects(enemyBox), "Projectiles should miss enemy");
    }

    @Test
    void playerOutOfBoundsLeft() {
        Player player = new Player(2,0, 20);
        player.moveLeft();

        assertTrue(player.getX() >= 0, "Player shouldn't be out of bounds, his position: " + player.getX());
    }

    @Test
    void playerOutOfBoundsRight() {
        Player player = new Player(748,0, 20);
        player.moveRight();

        assertTrue(player.getX() <= ImageId.BACKGROUND.getWidth() - ImageId.PLAYER.getWidth(),
                "Player shouldn't be out of bounds, his position: " + player.getX());
    }

    @Test
    void enemyLoosesLife() {
        int health = 1;
        int damage = 1;
        Enemy enemy = new BasicEnemy(10,10,health, System.currentTimeMillis());
        enemy.takeDamage(damage);
        assertTrue(enemy.getHealth() == health-damage,
                "Enemy should have "+(health-damage)+" lives left but has "+health+" lives");
    }

    @Test
    void projectileLeavesScreen() {
        Projectile p = new Projectile(100, -1, 5);
        assertTrue(p.isOffScreen(),
                "Projectile should be off screen when y < 0, position is "+p.getY());
    }

    @Test
    void playerProjectileMovesUpward() {
        Projectile p = new Projectile(100, 100, 5);
        p.update();

        assertTrue(p.getY() < 100,
                "Projectile should move upward, initial position: "+ 100+" position now is "+p.getY());
    }

}
