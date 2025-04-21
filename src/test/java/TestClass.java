import javafx.geometry.BoundingBox;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.BasicEnemy;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.Enemy;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.Player;
import semestralniprojekt.macham29.spaceinvaders.spaceinvaders.Projectile;

public class TestClass {

    @Test
    void testProjectileHitsBasicEnemy() {
        Projectile projectile = new Projectile(100,100,0);
        Enemy enemy = new BasicEnemy(100,100,1);

        BoundingBox projectileBox = projectile.getBoundingBox();
        BoundingBox enemyBox = enemy.getBoundingBox();

        assertTrue(projectileBox.intersects(enemyBox), "Projectiles should hit enemy");
    }

    @Test
    void testProjectileMissesEnemy() {
        Projectile projectile = new Projectile(100,20,0);
        Enemy enemy = new BasicEnemy(100,100,1);

        BoundingBox projectileBox = projectile.getBoundingBox();
        BoundingBox enemyBox = enemy.getBoundingBox();

        assertFalse(projectileBox.intersects(enemyBox), "Projectiles should miss enemy");
    }

    @Test
    void playerOutOfBoundsLeft() {
        Player player = new Player(0,0);
        player.moveLeft();
        assertTrue(player.getX() == 0, "Player shouldn't be out of bounds");
    }
}
