
package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.towers.*;

import static org.junit.jupiter.api.Assertions.*;

class ProjectileFactoryTest {

    @Test
    void createsArrow() {
        Projectile projectile = ProjectileFactory.createProjectile(ProjectileType.Arrow, 2, 3);

        assertInstanceOf(Arrow.class, projectile);
    }

    @Test
    void createsCannonball() {
        Projectile projectile = ProjectileFactory.createProjectile(ProjectileType.Cannonball, 2, 3);

        assertInstanceOf(Cannonball.class, projectile);
    }

    @Test
    void arrowHasCorrectDamage() {
        Projectile projectile = ProjectileFactory.createProjectile(ProjectileType.Arrow, 2, 3);

        assertEquals(10f, projectile.getDamage());
    }

    @Test
    void cannonballHasCorrectDamage() {
        Projectile projectile = ProjectileFactory.createProjectile(ProjectileType.Cannonball, 2, 3);

        assertEquals(20f, projectile.getDamage());
    }

    @Test
    void arrowHasCorrectPosition() {
        Projectile projectile = ProjectileFactory.createProjectile(ProjectileType.Arrow, 2, 3);

        assertEquals(2f, projectile.getColumn());
        assertEquals(3f, projectile.getRow());
    }
}
