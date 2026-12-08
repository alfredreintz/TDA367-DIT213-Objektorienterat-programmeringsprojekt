package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;

import java.util.ArrayList;


/**
 * Represents the player in the game.
 *
 * <p>The player owns a pool of resources which is increased passively over
 * time.
 * Other classes can register as
 * {@link PlayerListener} to be notified when the resources change
 * </p>
 *
 */
public class Player implements CurrencyListener {
    private int resources;
    private final int resourceTick = 25;
    private ArrayList<PlayerListener> listeners;

    // Attributes connected to the time
    private float timeSinceLastGain;
    private final float interval = 10f;

    /**
     * Creates a new player with the given amount of starting resources.
     *
     * @param startingResources the number of resources the player starts with
     */
    public Player(int startingResources){
        resources = startingResources;
        listeners = new ArrayList<>();
    }

    public int getResources(){
        return resources;
    }

    /**
     * Registers a listener that wants to be notified when the player's
     * resources have been updated.
     *
     * @param listener the listener to add
     * @see #unsubscribe(PlayerListener)
     */
    public void subscribe(PlayerListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Removes a previously registered listener so that it no longer
     * receives resource updates.
     *
     * @param listener the listener to remove
     */
    public void unsubscribe(PlayerListener listener) {
        this.listeners.remove(listener);
    }

    /**
     * Notifies all subscribed listeners about the new resource amount.
     *
     * @param resources the resource amount to pass on to the listeners
     */
    private void updateResources(int resources) {
        for (PlayerListener listener : this.listeners) {
            listener.resourceUpdate(resources);
        }
    }

    /**
     * Handles the passive resource gain. Called on every frame update.
     *
     * <p>Time is accumulated, and for every full interval that has passed
     * the player gains {@code resourceTick} resources.</p>
     *
     * @param delta the time since the last frame
     */
    public void update(float delta) {
        timeSinceLastGain += delta;
        while (timeSinceLastGain >= interval) {
            timeSinceLastGain -= interval;
            addResources(resourceTick);
            System.out.println(resources);
        }
    }

    /**
     * Adds resources to the player. Used by {@link #update(float)}, but also
     * intended for other uses, like selling plants.
     *
     * @param addAmount the number of resources to add
     */
    public void addResources(int addAmount){
        resources += addAmount;
        updateResources(resources);
    }

    /**
     *
     * @param removeAmount the amount of resources to be removed from players pool of resources
     * @return true if resources were removed, otherwise false
     */
    public boolean removeResources(int removeAmount){
        if (resources >= removeAmount){
            resources = resources - removeAmount;
            updateResources(resources);
            return true;
        }
        return false;
    }


}
