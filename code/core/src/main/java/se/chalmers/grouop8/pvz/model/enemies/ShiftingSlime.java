package se.chalmers.grouop8.pvz.model.enemies;

import java.util.Random;

import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathEvent;

/**
 * Implemented class FastSlime, extends the Enemy abstract class and serves as a fast slime enemy in the game.
 *
 * <p>
 * Serves as a faster enemy, as such primarily has faster movement speed.
 * </p>
 *
 */
public class ShiftingSlime extends Enemy{
    protected float maxHealth;
    Random random = new Random();
    private boolean hasShifted = false;
    
    /**
     * Constructor for a fast slime
     *
     */
    public ShiftingSlime(float X, float Y) {
        super(X, Y);
        attackDamage = 25f;
        health = 50f;
        maxHealth = health; // To do max health calculations and referals
        baseMovementSpeed = 0.2f;
        movementSpeed = baseMovementSpeed;
        attackCooldown = 0.7f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
    }

    @Override
    public void removeHealth(float damage) {
        health -= damage;
        // If the slime goes under 50% health, it shifts Y-axis up or down
        if (health <= maxHealth / 2 && !hasShifted) {
            shift();
            hasShifted = true;
        }
        if (health <= 0) {
            isDead = true;
            movementSpeed = 0f;
            listener.onEnemyDeath(new EnemyDeathEvent(this));
        }
    }
    
    /**
     * Method for shifting the slime, called from the overriden removeHealth method in the class
     */
    protected void shift() {

        // Ternary to get either 1f or -1f out of a boolean, was kinda a pain in the ass to do it another way
        float move = random.nextBoolean() ? 1f : -1f;

        // Cases where it shifts out of bounds, knock it to the other potential lane from it's original position instead
        if (getY() + move < 0) {
            // Bottom out of bounds
            move = 1f;
        } else if (getY() + move > ModelConfig.SPAWN_HEIGHT - 1) {
            // Ceiling out of bounds            
            move = -1f;
        }

        setY(getY() + move);
        colRect.setY(getY());
    }

    /**
     * Method for shifting the slime, primarily for controlled testing purposes where a set value is used for the moves instead of a random value
     *
     * @param move How many tiles the slime is to be moved, either negative (down) or positive (up)
     */
    public void shift(int move) {

       // Cases where it shifts out of bounds, knock it to the other potential lane from it's original position instead
        if (getY() + move < 0) {
            // Bottom out of bounds
            move = 1;
        } else if (getY() + move > ModelConfig.SPAWN_HEIGHT - 1) {
            // Ceiling out of bounds            
            move = -1;
        }

        setY(getY() + move);
        colRect.setY(getY());
    }

}
