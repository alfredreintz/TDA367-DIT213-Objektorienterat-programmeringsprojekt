package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;

/**
 * Represents the model logic for the in-game tower shop.
 * <p>
 * Tracks which {@link TowerType} entries can be purchased, whether the shop is
 * currently open, its grid coordinates, and delegates resource checks, spending,
 * and time-based updates to the underlying {@link Bank}.
 */
public class Shop {
    /**
     * The tower types that can be bought in this shop.
     */
    private ArrayList<TowerType> availableTowers;

    /**
     * Whether the shop is currently open.
     */
    private boolean shopOpen;

    /**
     * The bank holding the player's resources.
     */
    private Bank bank;

    /**
     * The grid column where the shop is positioned.
     */
    private int shopColumn;

    /**
     * The grid row where the shop is positioned.
     */
    private int shopRow;

    /**
     * Creates a new shop. The shop starts closed at grid position {@code (0, 0)}.
     *
     * @param towers the list of tower types available for purchase
     * @param bank   the bank used to check and spend resources and advance resource generation
     */
    public Shop(ArrayList<TowerType> towers, Bank bank) {
        this.availableTowers = towers;
        this.bank = bank;
        this.shopOpen = false;
        this.shopColumn = 0;
        this.shopRow = 0;
    }

    /**
     * Returns whether the shop is currently open.
     *
     * @return {@code true} if the shop is open, {@code false} otherwise
     */
    public boolean isShopOpen() {
        return shopOpen;
    }

    /**
     * Sets the grid column for the shop position.
     *
     * @param shopColumn the new column index
     */
    public void setShopColumn(int shopColumn) {
        this.shopColumn = shopColumn;
    }

    /**
     * Sets the grid row for the shop position.
     *
     * @param shopRow the new row index
     */
    public void setShopRow(int shopRow) {
        this.shopRow = shopRow;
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
     * Opens the shop at the tile shifted one column right and one row up
     * from the specified grid square.
     *
     * @param column the base grid column clicked by the player
     * @param row    the base grid row clicked by the player
     */
    public void openShop(int column, int row) {
        // Shift one tile right and one tile up relative to the clicked square
        column++;
        row++;

        System.out.println("SHOP HAS BEEN OPENED AT: (" + column + "," + row + ")");
        setShopColumn(column);
        setShopRow(row);
        shopOpen = true;
    }

    public int getShopRow() {
        return shopRow;
    }

    public int getShopColumn() {
        return shopColumn;
    }

    /**
     * Closes the shop.
     */
    public void closeShop() {
        System.out.println("SHOP HAS BEEN CLOSED");
        shopOpen = false;
    }

    /**
     * Advances shop-related state by updating the underlying {@link Bank}.
     *
     * @param delta the time elapsed since the last update, in seconds
     */
    public void update(float delta) {
        bank.update(delta);
    }

    /**
     * Attempts to buy a tower of the given type.
     * <p>
     * If the player has enough resources in the bank, the tower's cost is deducted
     * and the purchase succeeds. Otherwise, no resources are removed and the
     * purchase fails.
     *
     * @param towerType the type of tower to buy
     * @return {@code true} if the tower was purchased, {@code false} if the
     * player could not afford it
     */
    public boolean buyTower(TowerType towerType) {
        int cost = towerType.getCost();
        if (bank.getResources() >= cost) {
            bank.removeResources(cost);
            return true;
        }
        return false;
    }

    /**
     * Returns the tower types that the player can currently afford.
     * <p>
     * A tower type is included if its cost is less than or equal to the current
     * resource amount in the bank. The returned list is a new {@link ArrayList},
     * so modifying it does not affect {@link #getAvailableTowers()}.
     *
     * @return a new list of affordable {@link TowerType} entries, or an empty
     * list if none can be afforded
     * @see #getAvailableTowers()
     * @see #getResourceAmount()
     */
    public ArrayList<TowerType> getBuyableTowers() {
        ArrayList<TowerType> buyableTowers = new ArrayList<>();
        for (TowerType i : getAvailableTowers()) {
            if (i.getCost() <= getResourceAmount()) {
                buyableTowers.add(i);
            }
        }
        return buyableTowers;
    }
}
