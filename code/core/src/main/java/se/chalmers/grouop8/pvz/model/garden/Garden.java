package se.chalmers.grouop8.pvz.model.garden;

import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

public class Garden implements TowerDeathListener {
    private final int numCols;
    private final int numRows;

    private Tower[][] towerMatrices;
    private TowerFactory towerFactory;

    public Garden(int numCols, int numRows) {
        this.numCols = numCols;
        this.numRows = numRows;

        towerMatrices = new Tower[numCols][numRows];
        towerFactory = new TowerFactory();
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
    public void plantInGarden(TowerType type, int col, int row) {
        Tower newTower = towerFactory.CreatePlant(type, col, row);
        newTower.addDeathListener(this);
        towerMatrices[col][row] = newTower;
    }

    public void removeFromGarden(int col, int row) {
        towerMatrices[col][row] = null;
    }

    /**
     * The function get its position and prepares to remove the plant from the grid.
     *
     * @param event that triggers if a plant dies
     */
    @Override
    public void onPlantDeath(TowerDeathEvent event) {
        Tower deadTower = event.getPlant();

        int row = deadTower.getRow();
        int column = deadTower.getColumn();

        removeFromGarden(column, row);
    }

    public boolean isTileEmpty(int col, int row) {
        boolean isEmpty = towerMatrices[col][row] == null;
        return isEmpty;
    }

    public Tower[][] getPlants() {
        return towerMatrices;
    }

    public Integer[] getDimensions() {
        Integer[] dimensions = {numCols, numRows};

        return dimensions;
    }
}
