package se.chalmers.grouop8.pvz.model.monsters;
import se.chalmers.grouop8.pvz.model.Enemy;

/**
 * Implemented class BasicZombie, extends the Enemy abstract class and serves as the basic zombie enemy in the game.
 *
 * <p>
 * Serves as the basic enemy, as such it is meant to be basic. Medium movement speed, medium health and medium attack.
 * </p>
 *
 */
public class BasicZombie extends Enemy {

    private final String name = "Zombie";
    private int health = 10;
    private float attackDamage = 10f;
    private float movementSpeed = 15f;
    
    /**
     * Constructor for a basic zombie
     *
     * <p>Time is accumulated, and for every full interval that has passed
     * the player gains {@code resourceTick} resources.</p>
     *
     * @param delta the time since the last frame
     */
    public BasicZombie(float row, float column) {
        super(row, column);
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

    
    public void update(float delta) {
        // Zombie moving, currently from right to left
        float currentXPos = getRow();
        float newXPos = (currentXPos + movementSpeed * (delta * -1));
        setRow(newXPos);
    }


}
