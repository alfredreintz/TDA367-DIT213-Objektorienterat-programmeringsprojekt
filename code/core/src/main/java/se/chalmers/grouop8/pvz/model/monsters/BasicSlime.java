package se.chalmers.grouop8.pvz.model.monsters;

import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.plants.Tower;

/**
 * Implemented class BasicSlime, extends the Enemy abstract class and serves as the basic slime enemy in the game.
 *
 * <p>
 * Serves as the basic enemy, as such it is meant to be basic. Medium movement speed, medium health and medium attack.
 * </p>
 *
 */
public class BasicSlime extends Enemy {

    private static final String name = "Slime";
    // Attributes below are to be improved, works for now but don't like it that much
    final float baseMovementSpeed = 0.2f; // Movement speed that is to be reverted to in case of temporary alterations
    float attackTimer = 0f;
    /**
     * Constructor for a basic slime
     *
     */
    public BasicSlime(float X, float Y) {
        super(X, Y);
        attackDamage = 25f;
        health = 50f;
        movementSpeed = baseMovementSpeed;
        attackCooldown = 0.7f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
    }

    public String getName() {
        return name;
    }

    /**
     * Update method for basic slimes, the general behaviour that is to be applied each tick
     *
     * @param delta Variable used for global syncing, here used to appropriately apply the movement to each basic slime
     */
    public void update(float delta) {
        float currentXPos = getX();

        // Slime moving, currently from right to left
        float newXPos = (currentXPos + movementSpeed * (delta * -1));
        setX(newXPos);
        colRect.setX(newXPos);
        // Lose state, does not include any kind of "you lost"-screen or the like
        if (newXPos <= -1) {
            GameState.setGameState(MenuStates.LOSEMENU);
            // TODO: Improve the call of this method, wont work to have it only called from one slime class' position, e.g another type of slime gets to the xpos
            // Should be moved to TileMap where logic for enemies can be called
            GameModel.loseReset();
        }
    }

    /**
    * Method for basic slimes to attack a tower and apply its damage to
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
                attackTimer = 0f;
                if (tower.isDead()) {
                    movementSpeed = baseMovementSpeed;
                }
            }
        }
    }
}
