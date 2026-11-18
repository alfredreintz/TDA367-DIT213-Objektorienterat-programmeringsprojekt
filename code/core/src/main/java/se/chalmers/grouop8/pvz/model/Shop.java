package se.chalmers.grouop8.pvz.model;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Shop implements PlayerListener {
    ArrayList<Plant> availablePlants = new ArrayList<>(5);

    int resourceAmount = 0;

    public Shop() {
    }

    public ArrayList<Plant> getAvailablePlants() {
        return availablePlants;
    }

    public int getResourceAmount() {
        return resourceAmount;
    }

    void addPlant(Plant plant) {
        availablePlants.add(plant);
    }

    /**
     * Return true if a plant was successfully bought in the shop, otherwise, return false
     * @param indexOfPlant index of the element selected in the shop
     * @return {@code true} if an item was removed from the shop list
     *         {@code false} if not enough resources
     * @throws IndexOutOfBoundsException if {@code indexOfPlant} is larger than the last index of the shop list
     */
    boolean buyPlant(int indexOfPlant) {
        if (indexOfPlant > availablePlants.size()-1) {
            throw new IndexOutOfBoundsException("Index of plant does not exist, the maximum index is " + availablePlants.size());
        }

        int costOfPlant = 0; // availablePlants.get(indexOfPlant).geetCost()
        if (costOfPlant <= resourceAmount) {
            resourceAmount -= costOfPlant;
            removePlant(indexOfPlant);
            return true;
        }
        return false;
    }

    void removePlant(int indexOfPlant) {
        availablePlants.remove(indexOfPlant);
    }

    @Override
    public void resourceUpdate(int resources) {
        resourceAmount = resources;
    }
}
