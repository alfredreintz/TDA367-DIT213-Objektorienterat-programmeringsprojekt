package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.enemies.EnemyFactory;
import se.chalmers.grouop8.pvz.model.enemies.EnemyType;
import se.chalmers.grouop8.pvz.model.enemies.FastSlime;
import se.chalmers.grouop8.pvz.model.enemies.ShiftingSlime;
import se.chalmers.grouop8.pvz.model.towers.Tower;
import se.chalmers.grouop8.pvz.model.towers.TowerFactory;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for all the enemies
 */
public class EnemiesTest {

    @Test
    void fastSlimeIsFasterThanAllSlimes(){
        Enemy fastSlime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);
        Enemy basicSlime = EnemyFactory.createEnemy(EnemyType.BASICSLIME);
        Enemy fatSlime = EnemyFactory.createEnemy(EnemyType.FATSLIME);

        assertTrue(fastSlime.getMovementSpeed() > basicSlime.getMovementSpeed());
        assertTrue(fastSlime.getMovementSpeed() > fatSlime.getMovementSpeed());
    }

    @Test
    void removeHealthTakesAwayExpectedAmount(){
        Enemy fastSlime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);

        float healthBefore = fastSlime.getHealth();
        float expectedHealth = healthBefore - 5;
        fastSlime.removeHealth(5);
        assertEquals(expectedHealth, fastSlime.getHealth());
    }

    @Test
    void enemyDiesWhenHealthIsEqualToOrBelowZero() {
        // Health below zero
        Enemy belowZeroSlime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);
        belowZeroSlime.setDeathListener(event -> {});
        belowZeroSlime.removeHealth(1010012);
        assertTrue(belowZeroSlime.isDead());

        // Health equal to zero
        Enemy zeroSlime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);
        zeroSlime.setDeathListener(event -> {});
        zeroSlime.removeHealth(zeroSlime.getHealth());
        assertTrue(belowZeroSlime.isDead());
    }


    @Test
    void updateMovesSlimeLeftAndUpdatesHitbox() {
        FastSlime slime = new FastSlime(5f, 2f);
        float delta = 0.5f;
        float expectedX = 4.8f;

        slime.update(delta);

        assertEquals(expectedX, slime.getX());
        assertEquals(expectedX, slime.getHitBox().x);
        assertEquals(2f, slime.getY());
    }

    @Test
    void attackTowerRemovesMovementSpeed(){
        Enemy slime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);
        Tower tower = TowerFactory.CreateTower(TowerType.CannonTower,0,0);

        slime.attackTower(0.4f, tower);
        assertEquals(0, slime.getMovementSpeed());
    }

    @Test
    void killingTowerGrantsMovementSpeedBack(){
        Enemy slime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);
        Tower tower = TowerFactory.CreateTower(TowerType.CannonTower,0,0);

        float movementSpeedBeforeAttacking = slime.getMovementSpeed();
        slime.attackTower(1f, tower);
        float movementSpeedWhileAttacking = slime.getMovementSpeed();
        // Apply multiple attacks to kill tower
        for (int x = 0; x < 10; x++) {
            slime.attackTower(1f, tower);
        }
        float movementSpeedAfterAttacking = slime.getMovementSpeed();

        assertEquals(0.4f, movementSpeedAfterAttacking); // 0.4f is the base movement speed of fast slimes
        assertEquals(0f, movementSpeedWhileAttacking);
        assertEquals(movementSpeedBeforeAttacking, movementSpeedAfterAttacking); // Check so it gets it's original movement speed     
    }

    @Test
    void deadSlimeCantMove(){
        Enemy fastSlime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);
        fastSlime.setDeathListener(event -> {});

        float xPositionBeforeDying = fastSlime.getX();
        fastSlime.removeHealth(999999);
        fastSlime.update(0.4f);
        assertEquals(fastSlime.getX(), xPositionBeforeDying);
    }

    @Test
    void shiftingSlimeCannotMoveOutOfUpperBounds(){
        int yPos = 4;
        ShiftingSlime shiftingSlime = new ShiftingSlime(2, yPos);
        shiftingSlime.shift(1);

        // Test for the new yPos to be 1 less than what it originally was as the method should instead move the slime the opposite way
        assertEquals(yPos - 1, shiftingSlime.getY());
        assertEquals(yPos - 1, shiftingSlime.getHitBox().getY());
    }

    @Test
    void shiftingSlimeCannotMoveOutOfLowerBounds(){
        int yPos = 0;
        ShiftingSlime shiftingSlime = new ShiftingSlime(2, yPos);
        shiftingSlime.shift(-1);

        // Test for the new yPos to be 1 more than what it originally was as the method should instead move the slime the opposite way
        assertEquals(yPos + 1, shiftingSlime.getY());
        assertEquals(yPos + 1, shiftingSlime.getHitBox().getY());
    }

}
