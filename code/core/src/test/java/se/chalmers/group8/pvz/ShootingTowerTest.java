
package se.chalmers.group8.pvz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.towers.*;

import static org.junit.jupiter.api.Assertions.*;

class ShootingTowerTest {

    private ShootingTower tower;

    @BeforeEach
    void setUp() {
        tower = new CrossbowTower(2, 3, 100);
    }

    @Test
    void constructorSetsTowerType() {
        assertEquals(TowerType.ShootingTower, tower.getType());
    }

    @Test
    void noProjectileBeforeCooldown() {
        tower.update(1.0f);

        assertFalse(tower.hasProjectile());
    }

    @Test
    void createsProjectileAfterCooldown() {
        tower.update(1.5f);

        assertTrue(tower.hasProjectile());
        assertEquals(1, tower.getProjectiles().size());
    }

    @Test
    void createsMultipleProjectiles() {
        tower.update(1.5f);
        tower.update(1.5f);

        assertEquals(2, tower.getProjectiles().size());
    }

    @Test
    void projectileHasCorrectType() {
        tower.update(1.5f);

        Projectile projectile = tower.getProjectiles().get(0);

        assertInstanceOf(Arrow.class, projectile);
    }

    @Test
    void projectileHasCorrectDamage() {
        tower.update(1.5f);

        Projectile projectile = tower.getProjectiles().get(0);

        assertEquals(10f, projectile.getDamage());
    }

    @Test
    void cooldownCarriesOver() {
        tower.update(1.0f);
        tower.update(1.0f);

        assertEquals(1, tower.getProjectiles().size());
    }

    @Test
    void zeroDeltaDoesNotShoot() {
        tower.update(0f);

        assertFalse(tower.hasProjectile());
    }
}
