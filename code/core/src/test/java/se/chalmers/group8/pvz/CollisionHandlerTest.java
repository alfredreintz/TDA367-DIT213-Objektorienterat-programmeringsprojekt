
package se.chalmers.group8.pvz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.CollisionHandler;
import se.chalmers.grouop8.pvz.model.enemies.BasicSlime;
import se.chalmers.grouop8.pvz.model.towers.*;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CollisionHandlerTest {
    private CollisionHandler collisionHandler;
    private ArrayList<Tower> towers;
    private List<Enemy> enemies;

    @BeforeEach
    void setUp() {
        collisionHandler = new CollisionHandler();
        towers = new ArrayList<>();
        enemies = new ArrayList<>();
    }

    @Test
    void updateWorksWithNoTowers() {
        assertDoesNotThrow(
            () -> collisionHandler.update(0.1f, towers, enemies)
        );
    }

    @Test
    void updateWorksWithNoEnemies() {
        Tower tower = new ProductionTower(1, 1, 50);
        towers.add(tower);

        assertDoesNotThrow(
            () -> collisionHandler.update(0.1f, towers, enemies)
        );
    }

    @Test
    void productionTowerCanUpdateWithoutEnemies() {
        ProductionTower tower = new ProductionTower(1, 1, 50);

        towers.add(tower);

        assertDoesNotThrow(
            () -> collisionHandler.update(1f, towers, enemies)
        );
    }

    @Test
    void shootingTowerShootsWhenEnemyIsInRange() {
        CrossbowTower tower = new CrossbowTower(1, 1, 100);

        Enemy enemy = new BasicSlime(3, 1);

        towers.add(tower);
        enemies.add(enemy);

        collisionHandler.update(1.5f, towers, enemies);

        assertTrue(tower.hasProjectile());
    }

    @Test
    void shootingTowerDoesNotShootWhenEnemyIsOutOfRange() {
        CrossbowTower tower = new CrossbowTower(1, 1, 100);

        Enemy enemy = new BasicSlime(20, 20);

        towers.add(tower);
        enemies.add(enemy);

        collisionHandler.update(1.5f, towers, enemies);

        assertFalse(tower.hasProjectile());
    }

    @Test
    void projectileIsRemovedAfterCollision() {
        CrossbowTower tower = new CrossbowTower(1, 1, 100);

        Arrow arrow = new Arrow(3, 3, 10, 2);
        tower.addProjectile(arrow);

        Enemy enemy = new BasicSlime(3, 3);

        towers.add(tower);
        enemies.add(enemy);

        collisionHandler.update(0.1f, towers, enemies);

        assertFalse(tower.getProjectiles().contains(arrow));
    }

    @Test
    void projectileRemainsWhenThereIsNoCollision() {
        CrossbowTower tower = new CrossbowTower(1, 1, 100);

        Arrow arrow = new Arrow(2, 2, 10, 2);
        tower.addProjectile(arrow);

        Enemy enemy = new BasicSlime(20, 20);

        towers.add(tower);
        enemies.add(enemy);

        collisionHandler.update(0.1f, towers, enemies);

        assertTrue(tower.getProjectiles().contains(arrow));
    }

    @Test
    void projectileMovesWhenThereIsNoCollision() {
        CrossbowTower tower = new CrossbowTower(1, 1, 100);

        Arrow arrow = new Arrow(2, 2, 10, 2);
        tower.addProjectile(arrow);

        Enemy enemy = new BasicSlime(20, 20);

        towers.add(tower);
        enemies.add(enemy);

        collisionHandler.update(1f, towers, enemies);

        assertEquals(4f, arrow.getColumn(), 0.0001f);
    }

    @Test
    void projectileDamagesEnemyOnCollision() {
        CrossbowTower tower = new CrossbowTower(1, 1, 100);

        Arrow arrow = new Arrow(3, 3, 10, 2);
        tower.addProjectile(arrow);

        Enemy enemy = new BasicSlime(3, 3);

        float initialHealth = enemy.getHealth();

        towers.add(tower);
        enemies.add(enemy);

        collisionHandler.update(0.1f, towers, enemies);

        assertEquals(initialHealth - 10f, enemy.getHealth(), 0.0001f);
    }
}
