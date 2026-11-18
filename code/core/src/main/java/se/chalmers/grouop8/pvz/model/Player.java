package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;

import java.util.ArrayList;

public class Player {
    private int resources;
    private final int resourceTick = 10;
    private ArrayList<PlayerListener> listeners;

    // Attributes connected to the time
    private float timeSinceLastGain;
    private final float interval = 100f;


    public Player(int startingResources){
        resources = startingResources;
        listeners = new ArrayList<>();
    }

    public int getResources(){
        return resources;
    }

    /*
        Observer pattern - for all the classes that
        want to know if resources have updated
     */
    public void subscribe(PlayerListener listener) {
        this.listeners.add(listener);
    }

    public void unsubscribe(PlayerListener listener) {
        this.listeners.remove(listener);
    }

    private void updateResources(int resources) {
        for (PlayerListener listener : this.listeners) {
            listener.resourceUpdate(resources);
        }
    }

    /*
        This method is called upon every frame update within the game.
        It contains logic to increment resources passively
     */
    public void update(float delta) {
        timeSinceLastGain += delta;
        while (timeSinceLastGain >= interval) {
            timeSinceLastGain -= interval;
            addResources(resourceTick);
        }
    }

    // Both a helper method for the update function, but also
    // perhaps to be used when "selling" plants.
    public void addResources(int addAmount){
        resources += addAmount;
    }


}
