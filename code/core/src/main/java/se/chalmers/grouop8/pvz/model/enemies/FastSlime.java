package se.chalmers.grouop8.pvz.model.enemies;

import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.towers.Tower;

/**
 * Implemented class FastSlime, extends the Enemy abstract class and serves as a fast slime enemy in the game.
 *
 * <p>
 * Serves as a faster enemy, as such primarily has faster movement speed.
 * </p>
 *
 */
public class FastSlime extends Enemy{
    /**
     * Constructor for a fast slime
    *
    */
   public FastSlime(float X, float Y) {
        super(X, Y);
        attackDamage = 20f;
        baseMovementSpeed = 0.4f;
        health = 40f;
        movementSpeed = baseMovementSpeed;
        attackCooldown = 0.7f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
    }
}
