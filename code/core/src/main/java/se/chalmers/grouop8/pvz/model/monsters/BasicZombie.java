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
    Tower currentTower;
    /**
     * Constructor for a basic zombie
     *
     */
    public BasicZombie(float X, float Y) {
        super(X, Y);
        this.attackDamage = 10f;
        this.health = 10f;
        this.movementSpeed = 0.2f;
        this.attackCooldown = 1f;
        this.colRect = new Rectangle(X, Y, 0.7f,0.7f);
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

        // Not that good of a solution to making the enemies move after a tower they attacked is dead
        // Basically checking every update if the last attacked tower is gone or not, if it is, it starts moving at the baseMovementSpeed again
        if (currentTower != null && tileCheck(currentTower.getColumn(), currentTower.getRow()) == null) {
                movementSpeed = baseMovementSpeed;
                currentTower = null;
            }

        // Zombie moving, currently from right to left
        float newXPos = (currentXPos + movementSpeed * (delta * -1));
        setX(newXPos);
        colRect.setX(newXPos);
    }


    /**
    * Method for basic zombies to attack a tower and apply its damage to
    * 
    * @param delta Global time keeping for comparisons
    * @param tower Current tower that the method takes in to apply damage to and attack
    */
    public void attackTower(float delta, Tower tower) {
        if (tower != null) {
            currentTower = tower;
            movementSpeed = 0f;
            attackTimer += delta;
            if (attackTimer >= attackCooldown) {
                tower.removeHealth(attackDamage);
                attackTimer = 0f;
            }
        }
    }
}
