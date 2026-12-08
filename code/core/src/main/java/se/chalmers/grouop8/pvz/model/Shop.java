package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;

/**
 * The logic of the shop.
 * <p>
 * Used to make it possible for a player to buy towers with resources.
 * The shop keeps track of which towers are available for purchase, whether
 * the shop is currently open, and notifies registered {@link ShopListener}s
 * when the shop is toggled or when the player's resource amount changes.
 *
 * @see Bank
 * @see ShopListener
 * @see TowerType
 */
public class Shop {
    /** The tower types that can be bought in the shop. */
    private ArrayList<TowerType> availableTowers;

    /** Whether the shop is currently open. */
    private boolean shopOpen;

    /** Listeners that are notified about shop and resource changes. */
    private ArrayList<ShopListener> listeners;

    /** The bank holding the player's resources. */
    private Bank bank;

    public boolean isShopOpen() {
        return shopOpen;
    }

    /**
     * Creates a new shop. The shop is closed when created.
     *
     * @param towers the tower types available for purchase
     * @param bank   the bank used to pay for towers and to read the
     *               current resource amount
     */
    public Shop(ArrayList<TowerType> towers, Bank bank) {
        this.availableTowers = towers;
        this.bank = bank;
        this.shopOpen = false;

        this.listeners = new ArrayList<>();
    }

    /**
     * Returns the tower types that can be bought in this shop.
     *
     * @return the list of available tower types
     */
    public ArrayList<TowerType> getAvailableTowers() {
        return availableTowers;
    }

    /**
     * Returns the amount of resources the player currently has.
     *
     * @return the current resource amount in the bank
     */
    public int getResourceAmount() {
        return bank.getResources();
    }

    /**
     * Opens the shop at the position next to the given tile and notifies
     * all listeners.
     * <p>
     * The shop is placed one column and one row away from the given tile
     * (above and to the right of the clicked square).
     *
     * @param column the column of the clicked tile associated with the shop
     * @param row    the row of the clicked tile associated with the shop
     * @see ShopListener#toggleShop(int, int, boolean)
     */
    public void openShop(int column, int row) {
        // In order to open the shop in a tile top above to the right of the clicked square
        column++;
        row++;

        System.out.println("SHOP HAS BEEN OPENED AT: (" + column + "," + row + ")" );
        shopOpen = true;
        shopStageUpdate(column, row, true);
    }

    /**
     * Closes the shop and notifies all listeners.
     *
     * @see ShopListener#toggleShop(int, int, boolean)
     */
    public void closeShop() {
        System.out.println("SHOP HAS BEEN CLOSED AND MOVED TO: (0,0)" );
        shopOpen = false;
        shopStageUpdate(0, 0, false);
    }

    /**
     * Updates the shop's underlying bank. If the bank's resources have
     * changed as a result of the update, all listeners are notified of the
     * new resource amount.
     *
     * @param delta the time in seconds since the last update
     * @see ShopListener#updateResources(int)
     */
    public void update(float delta) {
        if (bank.update(delta)) {
            updateResourceListeners(bank.getResources());
        }
    }




    /**
     * Registers a listener that wants to be notified when the shop is
     * opened or closed, and when the resource amount changes.
     *
     * @param listener the listener to add
     * @see #unsubscribe(ShopListener)
     */
    public void subscribe(ShopListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Removes a previously registered listener so that it no longer
     * receives shop or resource updates.
     *
     * @param listener the listener to remove
     * @see #subscribe(ShopListener)
     */
    public void unsubscribe(ShopListener listener) {
        this.listeners.remove(listener);
    }

    /**
     * Notifies all subscribed listeners that the shop has been opened or
     * closed.
     *
     * @param targetColumn the column corresponding to the TileMap
     * @param targetRow    the row corresponding to the TileMap
     * @param open         {@code true} if the shop is opened,
     *                     {@code false} if it is closed
     */
    private void shopStageUpdate(int targetColumn, int targetRow, boolean open) {
        for (ShopListener listener : this.listeners) {
            listener.toggleShop(targetColumn, targetRow, open);
        }
    }

    /**
     * Notifies all subscribed listeners about the new resource amount.
     *
     * @param resourceAmount the new amount of resources
     */
    private void updateResourceListeners(int resourceAmount) {
        for (ShopListener listener : this.listeners) {
            listener.updateResources(resourceAmount);
        }
    }

    /**
     * Attempts to buy a tower of the given type.
     * <p>
     * If the player has enough resources, the cost of the tower is removed
     * from the bank and all listeners are notified of the new resource
     * amount. Otherwise nothing happens.
     *
     * @param towerType the type of tower to buy
     * @return {@code true} if the tower was bought, {@code false} if the
     *         player could not afford it
     */
    public boolean buyTower(TowerType towerType) {
        int cost = towerType.getCost();
        if (bank.getResources() >= cost) {
            bank.removeResources(cost);
            updateResourceListeners(bank.getResources());
            return true;
        }
        return false;
    }


    /**
     * Returns the tower types that the player can currently afford.
     * <p>
     * A tower type is considered buyable if its cost is less than or equal to
     * the amount of resources currently in the bank. The returned list is a new
     * list, so modifying it does not affect the shop's available towers.
     *
     * @return a new list containing every available tower type whose cost does
     *         not exceed the current resource amount, or an empty list if the
     *         player cannot afford any of them
     * @see #getAvailableTowers()
     * @see #getResourceAmount()
     */
    public ArrayList<TowerType> getBuyableTowers(){
        ArrayList<TowerType> buyableTowers = new ArrayList<>();
        for (TowerType i : getAvailableTowers()){
            if (i.getCost() <= getResourceAmount()){
                buyableTowers.add(i);
            }
        }
        return buyableTowers;
    }

}
