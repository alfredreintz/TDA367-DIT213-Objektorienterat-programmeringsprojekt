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

    public void plantInGarden(PlantType type, int col, int row) {
        Plant newPlant = plantFactory.CreatePlant(type, col, row);
        newPlant.addDeathListener(this);
        plantMatrix[col][row] = newPlant;
    }

    public void removeFromGarden(int col, int row) {
        plantMatrix[col][row] = null;
    }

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
