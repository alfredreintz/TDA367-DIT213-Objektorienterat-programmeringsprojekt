package se.chalmers.grouop8.pvz.model.monsters;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.plants.Tower;

/**
 * Implemented class BasicZombie, extends the Enemy abstract class and serves as the basic zombie enemy in the game.
 *
 * <p>
 * Serves as the basic enemy, as such it is meant to be basic. Medium movement speed, medium health and medium attack.
 * </p>
 *
 */
public class BasicZombie extends Enemy {

    private static final String name = "Zombie";
    // Attributes below are to be improved, works for now but don't like it that much
    final float baseMovementSpeed = 0.2f;
    float attackTimer = 0f;
    /**
     * Constructor for a basic zombie
     *
     */
    public BasicZombie(float X, float Y) {
        super(X, Y);
        attackDamage = 10f;
        health = 10f;
        movementSpeed = 0.2f;
        attackCooldown = 1f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
    }

    public String getName() {
        return name;
    }

    /**
     * Update method for basic zombies, the general behaviour that is to be applied each tick
     *
     * @param delta Variable used for global syncing, here used to appropriately apply the movement to each basic zombie
     */
    public void update(float delta) {
        float currentXPos = getX();

        // Zombie moving, currently from right to left
        float newXPos = (currentXPos + movementSpeed * (delta * -1));
        setX(newXPos);
        colRect.setX(newXPos);
        // Lose state, does not include any kind of "you lost"-screen or the like
        if (newXPos <= -1) {
            System.out.println("YOU LOST");
            Gdx.app.exit();
            System.exit(0);
        }
    }

    /**
    * Method for basic zombies to attack a tower and apply its damage to
    *
    * @param delta Global time keeping for comparisons
    * @param tower Current tower that the method takes in to apply damage to and attack
    */
    public void attackTower(float delta, Tower tower) {
        if (tower != null) {
            movementSpeed = 0f;
            attackTimer += delta;
            if (attackTimer >= attackCooldown) {
                tower.removeHealth(attackDamage);
                removeHealth(5f);
                attackTimer = 0f;
                if (tower.isDead()) {
                    movementSpeed = baseMovementSpeed;
                }
            }
        }
    }
}
