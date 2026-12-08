package se.chalmers.grouop8.pvz.model;


/**
 * Represents the player in the game.
 *
 * <p>The player owns a pool of resources which is increased passively over
 * time.
 * </p>
 *
 */
public class Bank {
    private final static int resourceTick = 25; // Amount by which resources increase every interval
    private final static float interval = 10f; // Size of time interval

    private int resources;
    // Attributes connected to the time
    private float timeSinceLastGain;

    /**
     * Creates a new player with the given amount of starting resources.
     *
     * @param startingResources the number of resources the player starts with
     */
    public Bank(int startingResources){
        resources = startingResources;
        timeSinceLastGain = 0;
    }

    public int getResources(){
        return resources;
    }

    /**
     * Handles the passive resource gain. Called on every frame update.
     *
     * <p>Time is accumulated, and for every full interval that has passed
     * the player gains {@code resourceTick} resources.</p>
     *
     * @param delta the time since the last frame
     */
    public boolean update(float delta) {
        timeSinceLastGain += delta;
        while (timeSinceLastGain >= interval) {
            timeSinceLastGain -= interval;
            addResources(resourceTick);
            System.out.println("Resources increased to " + resources);
            return true;
        }
        return false;
    }

    /**
     * Adds resources to the player. Used by {@link #update(float)}, but also
     * intended for other uses, like selling plants.
     *
     * @param addAmount the number of resources to add
     */
    public void addResources(int addAmount){
        resources += addAmount;
    }

    /**
     *
     * @param removeAmount the amount of resources to be removed from players pool of resources
     * @return true if resources were removed, otherwise false
     */
    public boolean removeResources(int removeAmount){
        if (resources >= removeAmount){
            resources = resources - removeAmount;
            return true;
        }
        return false;
    }


}
