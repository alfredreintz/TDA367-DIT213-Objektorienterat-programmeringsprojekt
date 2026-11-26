package se.chalmers.grouop8.pvz.model.monsters;

import com.badlogic.gdx.math.Rectangle;

/**
 * Implemented class BasicZombie, extends the Enemy abstract class and serves as the basic zombie enemy in the game.
 *
 * <p>
 * Serves as the basic enemy, as such it is meant to be basic. Medium movement speed, medium health and medium attack.
 * </p>
 *
 */
public class BasicZombie extends Enemy {

    // TODO: Design adequate stats for basic zombie
    private final String name = "Zombie";
    private int health = 10;
    private float attackDamage = 10f;
    private float movementSpeed = 0.2f;
    
    /**
     * Constructor for a basic zombie
     *
     * <p>Time is accumulated, and for every full interval that has passed
     * the player gains {@code resourceTick} resources.</p>
     *
     * @param delta the time since the last frame
     */
    public BasicZombie(float X, float Y) {
        // TODO: Check over the code if swapping X, Y params affects anything
        super(X, Y);
        this.colRect = new Rectangle(X, Y, 0.7f,0.7f);
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public float getAttackDamage() {
        return attackDamage;
    }

    public float getMovementSpeed() {
        return movementSpeed;
    }

    public void removeHealth(int damage) {
        health -= damage;
    }

    @Override
    public void setMovementSpeed(float newMovementSpeed) {
        this.movementSpeed = newMovementSpeed;
    }
    
    public void update(float delta) {
        // Zombie moving, currently from right to left
        float currentXPos = getX();
        float newXPos = (currentXPos + movementSpeed * (delta * -1));
        setX(newXPos);
        colRect.setX(newXPos);
    }
}
