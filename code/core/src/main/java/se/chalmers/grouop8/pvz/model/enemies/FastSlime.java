package se.chalmers.grouop8.pvz.model.enemies;

import com.badlogic.gdx.math.Rectangle;

import se.chalmers.grouop8.pvz.model.towers.Tower;

public class FastSlime extends Enemy{
    // Attributes below are to be improved, works for now but don't like it that much
    final float baseMovementSpeed = 0.4f;
    float attackTimer = 0f;
    /**
     * Constructor for a fast slime
     *
     */
    public FastSlime(float X, float Y) {
        super(X, Y);
        attackDamage = 20f;
        health = 40f;
        movementSpeed = 0.4f;
        attackCooldown = 0.7f;
        height = 0.7f;
        width = 0.7f;
        colRect = new Rectangle(X, Y, width, height);
        isDead = false;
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
}
