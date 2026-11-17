package se.chalmers.grouop8.pvz.model;

public class Garden {
    private final int numCols;
    private final int numRows;
    
    private Plant[][] plantMatrix;

    public Garden(int numCols, int numRows) {
        this.numCols = numCols;
        this.numRows = numRows;

        plantMatrix = new Plant[numCols][numRows];
    }

    public void plantInGarden(Plant plant, int col, int row) {
        plantMatrix[col][row] = plant;
    }

    public void removeFromGarden(int col, int row) {
        plantMatrix[col][row] = null;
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
