package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;

/**
 * The logic of the shop
 * <p>
 * Used to make it possible for a player to buy towers with resources
 */
public class Shop {
    private ArrayList<TowerType> availableTowers;
    private boolean shopOpen;
    private ArrayList<ShopListener> listeners;
    private Bank bank;

    private int resourceAmount = 0;

    public Shop(ArrayList<TowerType> towers, Bank bank) {
        this.availableTowers = towers;
        this.bank = bank;
        this.shopOpen = false;

        listeners = new ArrayList<>();
    }

    public ArrayList<TowerType> getAvailableTowers() {
        return availableTowers;
    }

    public int getResourceAmount() {
        return bank.getResources();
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

    public void update(float delta){
        if (bank.update(delta)){
            updateResourceListeners(bank.getResources());
        }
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
            listener.toggleShop(targetColumn, targetRow, open);
        }
    }

    private void updateResourceListeners(int resourceAmount){
        for (ShopListener listener : this.listeners) {
            listener.updateResources(resourceAmount);
        }
    }




    /**
     *
     * @param towerType specified tower to buy
     * @return true if tower has been bought, false otherwise
     */
    public boolean buyTower(TowerType towerType) {
        int cost = towerType.getCost();
        if(bank.getResources() >= cost){
            bank.removeResources(cost);
            updateResourceListeners(bank.getResources());
            return true;
        }
        return false;
    }

}
