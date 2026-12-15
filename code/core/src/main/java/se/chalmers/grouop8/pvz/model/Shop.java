package se.chalmers.grouop8.pvz.model;

import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.util.ArrayList;
import java.util.Objects;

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
    private final ArrayList<TowerType> availableTowers;

    /**
     * Whether the shop is currently open.
     */
    private boolean shopOpen;

    /**
     * The bank holding the player's resources.
     */
    private final Bank bank;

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
     * @throws NullPointerException if {@code towers} or {@code bank} is {@code null}
     */
    public Shop(ArrayList<TowerType> towers, Bank bank) {
        Objects.requireNonNull(towers, "availableTowers must not be null");
        this.availableTowers = new ArrayList<>(towers);
        this.bank = Objects.requireNonNull(bank, "bank must not be null");
        this.shopOpen = false;
        this.shopColumn = 0;
        this.shopRow = 0;
    }

    public void addResources(int amount){
        bank.addResources(amount);
        System.out.println("Resources have been added and are now " + getResourceAmount());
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
     * @throws IllegalArgumentException if {@code shopColumn} is negative
     */
    public void setShopColumn(int shopColumn) {
        if (shopColumn < 0) {
            throw new IllegalArgumentException("shopColumn cannot be negative: " + shopColumn);
        }
        this.shopColumn = shopColumn;
    }

    /**
     * Sets the grid row for the shop position.
     *
     * @param shopRow the new row index
     * @throws IllegalArgumentException if {@code shopRow} is negative
     */
    public void setShopRow(int shopRow) {
        if (shopRow < 0) {
            throw new IllegalArgumentException("shopRow cannot be negative: " + shopRow);
        }
        this.shopRow = shopRow;
    }

    /**
     * Returns the tower types that can be bought in this shop.
     *
     * @return the list of available tower types
     */
    public ArrayList<TowerType> getAvailableTowers() {
        return new ArrayList<>(availableTowers);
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
     * @throws IllegalArgumentException if {@code column} or {@code row} is negative
     */
    public void openShop(int column, int row) {
        if (column < 0 || row < 0) {
            throw new IllegalArgumentException(
                "Grid coordinates cannot be negative: (" + column + ", " + row + ")"
            );
        }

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
     * @throws IllegalArgumentException if {@code delta} is negative or not finite
     */
    public void update(float delta) {
        if (Float.isNaN(delta) || Float.isInfinite(delta) || delta < 0f) {
            throw new IllegalArgumentException("delta must be a non-negative finite number: " + delta);
        }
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
     * @throws IllegalArgumentException if {@code towerType} is {@code null} or has a negative cost
     */
    public boolean buyTower(TowerType towerType) {
        if (towerType == null) {
            throw new IllegalArgumentException("towerType must not be null");
        }

        int cost = towerType.getCost();
        if (cost < 0) {
            throw new IllegalArgumentException("Tower cost cannot be negative: " + cost);
        }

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
        int currentResources = getResourceAmount();

        for (TowerType tower : availableTowers) {
            if (tower == null) {
                continue;
            }
            int cost = tower.getCost();
            if (cost < 0) {
                throw new IllegalStateException("Tower has negative cost: " + tower);
            }
            if (cost <= currentResources) {
                buyableTowers.add(tower);
            }
        }

        return buyableTowers;
    }
}

