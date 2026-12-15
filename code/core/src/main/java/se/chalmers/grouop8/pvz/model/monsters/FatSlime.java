package se.chalmers.grouop8.pvz.model.monsters;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;
import se.chalmers.grouop8.pvz.model.towers.Tower;

public class FatSlime extends Enemy{
    // Attributes below are to be improved, works for now but don't like it that much
    final float baseMovementSpeed = 0.15f;
    float attackTimer = 0f;
    /**
     * Constructor for a basic slime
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
            System.out.println("YOU LOST");
            Gdx.app.exit();
            System.exit(0);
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
