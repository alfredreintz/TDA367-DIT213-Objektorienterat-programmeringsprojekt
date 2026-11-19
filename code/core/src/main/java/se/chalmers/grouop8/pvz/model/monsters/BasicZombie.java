package se.chalmers.grouop8.pvz.model.monsters;
import se.chalmers.grouop8.pvz.model.Monster;


public class BasicZombie extends Monster {

    private final String name = "Zombie";
    private int health = 10;
    private float attackDamage = 10f;
    private float movementSpeed = 10f;
    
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

    // @Override
    public void update(float delta) {
        // Zombie moving, currently from right to left
        float currentXPos = getRow();
        float newXPos = (currentXPos + movementSpeed * (delta * -1));
        setRow(newXPos);
    }


}
