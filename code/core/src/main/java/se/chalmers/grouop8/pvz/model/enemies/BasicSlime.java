package se.chalmers.grouop8.pvz.model.enemies;

import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.towers.Tower;

/**
 * Implemented class BasicSlime, extends the Enemy abstract class and serves as the basic slime enemy in the game.
 *
 * <p>
 * Serves as the basic enemy, as such it is meant to be basic. Medium movement speed, medium health and medium attack.
 * </p>
 *
 */
public class BasicSlime extends Enemy {

    // Attributes below are to be improved, works for now but don't like it that much
    /**
     * Constructor for a basic slime
     *
     */
    public BasicSlime(float X, float Y) {
        super(X, Y);
        attackDamage = 25f;
        health = 50f;
        baseMovementSpeed = 0.2f; // Movement speed that is to be reverted to in case of temporary alterations
        movementSpeed = baseMovementSpeed;
        attackCooldown = 0.7f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
    }
}
