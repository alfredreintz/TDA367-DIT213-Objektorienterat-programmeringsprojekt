package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;

/**
 * The logic of the shop
 * <p>
 * Used to make it possible for a player to buy towers with resources
 * Registered as
 * {@link PlayerListener}
 */
public class Shop implements PlayerListener {
    private ArrayList<Tower> availableTowers;
    private boolean shopOpen;
    private ArrayList<ShopListener> listeners;

    int resourceAmount = 0;

    public Shop(ArrayList<Tower> towers) {
        this.availableTowers = towers;
        this.shopOpen = false;
        listeners = new ArrayList<>();
    }

    public ArrayList<Tower> getAvailablePlants() {
        return availableTowers;
    }

    public int getResourceAmount() {
        return resourceAmount;
    }

    /**
     *
     * @param column the column associated with the shop
     * @param row the row associated with the shop
     * */
    public void openShop(int column, int row){
        // In order to open the shop in a tile top above to the right of the clicked square
        column++;
        row++;

        shopStageUpdate(column, row, true);
    }

    public void closeShop(){
        shopStageUpdate(0, 0, false);
    }

    /**
     * Registers a listener that wants to be notified when the shop
     * is open.
     *
     * @param listener the listener to add
     * @see #unsubscribe(ShopListener)
     */
    public void subscribe(ShopListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Removes a previously registered listener so that it no longer
     * receives resource updates.
     *
     * @param listener the listener to remove
     */
    public void unsubscribe(ShopListener listener) {
        this.listeners.remove(listener);
    }

    /**
     * Notifies all subscribed listeners about the new resource amount.
     *
     * @param targetColumn the column corresponding to the TileMap
     * @param targetRow the column corresponding to the TileMap
     * @param open whether the shop is open or closed
     */
    private void shopStageUpdate(int targetColumn, int targetRow, boolean open) {
        for (ShopListener listener : this.listeners) {
            listener.updateShop(targetColumn, targetRow, open);
        }
    }

    /**
     * Return true if a plant was successfully bought in the shop, otherwise, return false
     * @param indexOfPlant index of the element selected in the shop
     * @return {@code true} if an item was removed from the shop list
     *         {@code false} if not enough resources
     * @throws IndexOutOfBoundsException if {@code indexOfPlant} is larger than the last index of the shop list
     */
    public boolean buyTower(int indexOfPlant) {
        System.out.println("Reacted on input");
        if (indexOfPlant > availableTowers.size()-1) {
            throw new IndexOutOfBoundsException("Index of plant does not exist, the maximum index is " + availableTowers.size());
        }

        int costOfPlant = 0; // availablePlants.get(indexOfPlant).getCost()
        if (costOfPlant <= resourceAmount) {
            resourceAmount -= costOfPlant;
            removePlant(indexOfPlant);
            return true;
        }
        return false;
    }

    void removePlant(int indexOfPlant) {
        availableTowers.remove(indexOfPlant);
    }

    @Override
    public void resourceUpdate(int resources) {
        resourceAmount = resources;
    }
}
