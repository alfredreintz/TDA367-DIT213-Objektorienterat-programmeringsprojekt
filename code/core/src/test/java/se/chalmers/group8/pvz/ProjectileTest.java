
package se.chalmers.group8.pvz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.towers.*;

import static org.junit.jupiter.api.Assertions.*;

class ProjectileTest {

    private Projectile projectile;

    @BeforeEach
    void setUp() {
        projectile = new Arrow(2, 3, 10f, 2f);
    }

    @Test
    void constructorSetsDamage() {
        assertEquals(10f, projectile.getDamage());
    }

    @Test
    void constructorSetsPosition() {
        assertEquals(2f, projectile.getColumn());
        assertEquals(3f, projectile.getRow());
    }

    @Test
    void updateMovesProjectile() {
        projectile.update(1f);

        assertEquals(4f, projectile.getColumn());
        assertEquals(3f, projectile.getRow());
    }

    @Test
    void updateWithZeroDeltaDoesNotMove() {
        projectile.update(0f);

        assertEquals(2f, projectile.getColumn());
    }

    @Test
    void updateMultipleTimesMovesCorrectly() {
        projectile.update(1f);
        projectile.update(2f);

        assertEquals(8f, projectile.getColumn());
    }

    @Test
    void hitBoxMovesWithProjectile() {
        projectile.update(1f);

        assertEquals(projectile.getColumn(), projectile.getHitBox().x, 0.0001f);
    }

    @Test
    void hitBoxHasCorrectDimensions() {
        assertEquals(0.15f, projectile.getHitBox().width, 0.0001f);
        assertEquals(0.15f, projectile.getHitBox().height, 0.0001f);
    }
}
