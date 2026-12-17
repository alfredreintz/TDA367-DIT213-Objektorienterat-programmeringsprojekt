package se.chalmers.grouop8.pvz.model.enemies;

import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.towers.Tower;

/**
 * Implemented class FatSlime, extends the Enemy abstract class and serves as a fat/tanky slime enemy in the game.
 *
 * <p>
 * Serves as a tankier enemy, as such has primarily relatively high health.
 * </p>
 *
 */
public class FatSlime extends Enemy{
    // Attributes below are to be improved, works for now but don't like it that much

    /**
     * Constructor for a fat slime
     *
     */
    public FatSlime(float X, float Y) {
        super(X, Y);
        attackDamage = 25f;
        health = 120f;
        baseMovementSpeed = 0.15f;
        movementSpeed = baseMovementSpeed;
        attackCooldown = 0.7f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
    }
}
