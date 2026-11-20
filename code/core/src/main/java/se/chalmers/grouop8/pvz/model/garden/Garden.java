package se.chalmers.grouop8.pvz.model.garden;

import se.chalmers.grouop8.pvz.model.plants.Plant;
import se.chalmers.grouop8.pvz.model.plants.PlantFactory;
import se.chalmers.grouop8.pvz.model.plants.PlantType;

public class Garden implements PlantDeathListener {
    private final int numCols;
    private final int numRows;

    private Plant[][] plantMatrix;
    private PlantFactory plantFactory;

    public Garden(int numCols, int numRows) {
        this.numCols = numCols;
        this.numRows = numRows;

        plantMatrix = new Plant[numCols][numRows];
        plantFactory = new PlantFactory();
    }

    /**
     * Select which plant type you want, where it should go, and it's sent of to the
     * factory to be completed and returned.
     * Also adds the garden as a listener to when the plant dies.
     *
     * @param type of plant
     * @param col position in grid
     * @param row position in grid
     */
    public void plantInGarden(PlantType type, int col, int row) {
        Plant newPlant = plantFactory.CreatePlant(type, col, row);
        newPlant.addDeathListener(this);
        plantMatrix[col][row] = newPlant;
    }

    public void removeFromGarden(int col, int row) {
        plantMatrix[col][row] = null;
    }

    /**
     * The function get its position and prepares to remove the plant from the grid.
     *
     * @param event that triggers if a plant dies
     */
    @Override
    public void onPlantDeath(PlantDeathEvent event) {
        Plant deadPlant = event.getPlant();

        int row = deadPlant.getRow();
        int column = deadPlant.getColumn();

        removeFromGarden(column, row);
    }

    public boolean isTileEmpty(int col, int row) {
        boolean isEmpty = plantMatrix[col][row] == null;
        return isEmpty;
    }

    public Plant[][] getPlants() {
        return plantMatrix;
    }

    public Integer[] getDimensions() {
        Integer[] dimensions = {numCols, numRows};

        return dimensions;
    }
}
