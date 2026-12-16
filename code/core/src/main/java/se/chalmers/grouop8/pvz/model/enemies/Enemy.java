package se.chalmers.grouop8.pvz.model.enemies;
import com.badlogic.gdx.math.Rectangle;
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
    private float Y; // Y-coordinate
    private float X; // X-coordinate
    float width;
    float height;
    float attackDamage;
    float health;
    float movementSpeed;
    float attackCooldown;

    boolean isDead;
    protected Rectangle colRect;

    private EnemyDeathListener listener;

    public Enemy(float X, float Y) {
        this.X = X;
        this.Y = Y;
    }

    public boolean isDead() {
        return isDead;
    }

    public abstract void attackTower(float delta, Tower tower);

    public abstract void update(float delta);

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

    public void removeHealth(float damage) {
        health -= damage;
        if (health <= 0) {
            isDead = true;
            movementSpeed = 0f;
            listener.onEnemyDeath(new EnemyDeathEvent(this));

        }
    }

    public void setDeathListener(EnemyDeathListener listener) {
        this.listener = listener;
    }
}
