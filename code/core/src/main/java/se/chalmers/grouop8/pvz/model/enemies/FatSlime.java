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
    final float baseMovementSpeed = 0.15f;
    float attackTimer = 0f;
    /**
     * Constructor for a fat slime
     *
     */
    public FatSlime(float X, float Y) {
        super(X, Y);
        attackDamage = 25f;
        health = 120f;
        movementSpeed = 0.15f;
        attackCooldown = 0.7f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
    }

    /**
     * Method for fat slimes to attack a tower and apply its damage to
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
