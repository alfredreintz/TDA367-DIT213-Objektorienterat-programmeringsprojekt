package se.chalmers.grouop8.pvz.model.plants;

import se.chalmers.grouop8.pvz.model.garden.PlantDeathEvent;
import se.chalmers.grouop8.pvz.model.garden.PlantDeathListener;

import java.util.ArrayList;

public abstract class Plant implements Purchaseable {
    private final int column;
    private final int row;

    private int health;

    private boolean dead = false;
    private final ArrayList<PlantDeathListener> deathListeners = new ArrayList<>();

    public Plant(int column, int row, int health) {
        this.column = column;
        this.row = row;
        this.health = health;
    }

    public void update(float delta) {
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean isDead() {
        return dead;
    }

    public void addDeathListener(PlantDeathListener listener) {
        deathListeners.add(listener);
    }

    public void removeDeathListener(PlantDeathListener listener) {
        deathListeners.remove(listener);
    }

    /**
     * Notifies the listeners (the garden) about the plants death and that it should be removed
     */
    public void die() {
        if (dead) {
            return;
        }

        dead = true;

        PlantDeathEvent event = new PlantDeathEvent(this);
        for (PlantDeathListener listener : new ArrayList<>(deathListeners)) {
            listener.onPlantDeath(event);
        }

        deathListeners.clear();
    }

    /**
     * Simply removes health from the plant, if it "dies" it triggers the die() function.
     *
     * @param damage how much damage the plant should take
     */
    public void removeHealth(int damage) {
        if (health <= 0 || dead) {
            return;
        }

        health -= damage;

        if (health <= 0) {
            health = 0;
            die();
        }
    }
}
