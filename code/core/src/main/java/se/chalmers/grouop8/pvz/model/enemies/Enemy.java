package se.chalmers.grouop8.pvz.model.enemies;
import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathEvent;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathListener;
import se.chalmers.grouop8.pvz.model.towers.Tower;
/**
 * Abstract class for enemies to extend from.
 *
 * <p>
 * Each enemy requires a health value, an attack damage value, an attack cooldown value and a movement speed value as basics
 * </p>
 *
 */
public abstract class Enemy {
    protected float Y; // Y-coordinate
    protected float X; // X-coordinate
    protected float width;
    protected float height;
    protected float attackDamage;
    protected float health;
    protected float movementSpeed;
    protected float baseMovementSpeed; // The movement speed to be referred back to if temporary speed modifications are applied to the specific enemy
    protected float attackCooldown;
    
    protected float attackTimer;
    
    boolean isDead;
    protected Rectangle colRect;

    protected EnemyDeathListener listener;

    public Enemy(float X, float Y) {
        this.X = X;
        this.Y = Y;
        attackTimer = 0f;
    }

    public boolean isDead() {
        return isDead;
    }

    /**
     * Update the entire position of a slime, including the hitbox
     *
     * @param newXPos The x-coordinate that the slime is to be updated with
     * @param newYPos The y-coordinate that the slime is to be updated with
    */
    public void moveEntireSlime(float newXPos, float newYPos) {
        setY(newYPos);
        colRect.setY(newYPos);

        setX(newXPos);
        colRect.setX(newXPos);
    }

    /**
     * Update method for slimes, the general behaviour that is to be applied each tick
     *
     * @param delta Variable used for global syncing, here used to appropriately apply the movement to each basic slime
     */
    public void update(float delta) {
        float currentXPos = getX();

        // Slime moving, currently from right to left
        float newXPos = (currentXPos + movementSpeed * (delta * -1));
        setX(newXPos);
        colRect.setX(newXPos);
        // lose state
        if (newXPos <= -1) {
            GameState.setGameState(MenuStates.LOSEMENU);
        }
    }

    public float getY() {
        return Y;
    }

    public float getX() {
        return X;
    }

    public float getHeight() {
        return height;
    }

    public float getWidth() {
        return width;
    }

    public void setX(float newPos) {
        this.X = newPos;
    }

    public void setY(float newPos) {
        this.Y = newPos;
    }

    public void setAttackDamage(float newAttackDamage) {
        attackDamage = newAttackDamage;
    }

    public void setMovementSpeed(float newMovementSpeed) {
        movementSpeed = newMovementSpeed;
    }

    public Rectangle getHitBox() {
        return colRect;
    }

    public float getAttackDamage() {
        return attackDamage;
    }

    public float getMovementSpeed() {
        return movementSpeed;
    }

    public float getHealth() {
        return health;
    }

    /**
     * Method for fast slimes to attack a tower and apply its damage to
     *
     * @param delta Global time keeping for comparisons
     * @param tower Current tower that the method takes in to apply damage to and attack
     */
    public void removeHealth(float damage) {
        health -= damage;
        if (health <= 0) {
            isDead = true;
            movementSpeed = 0f;
            listener.onEnemyDeath(new EnemyDeathEvent(this));
        }
    }

    /**
     * Method for fast slimes to attack a tower and apply its damage to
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

    public void setDeathListener(EnemyDeathListener listener) {
        this.listener = listener;
    }
}
