package se.chalmers.grouop8.pvz.model.garden;

import se.chalmers.grouop8.pvz.model.TowerDeathEvent;
import se.chalmers.grouop8.pvz.model.TowerDeathListener;
import se.chalmers.grouop8.pvz.model.TowerHandler;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;

import static com.badlogic.gdx.math.MathUtils.floor;

public class Garden implements TowerDeathListener {
    private final int numCols;
    private final int numRows;

    private ArrayList<Tower> towerList = new ArrayList<>();
    private ArrayList<Enemy> enemyList = new ArrayList<>();

    private final TowerFactory towerFactory;
    private final TowerHandler towerHandler;

    private Tower[][] towerMatrices;

    public Garden(int numCols, int numRows) {
        this.numCols = numCols;
        this.numRows = numRows;

        towerMatrices = new Tower[numCols][numRows];
        towerFactory = new TowerFactory();
        towerHandler = new TowerHandler();
    }

    public void update(float delta) {
        towerHandler.update(delta, towerList, enemyList);
    }

    /**
     * Select which plant type you want, where it should go, and it's sent of to the
     * factory to be completed and returned.
     * Also adds the garden as a listener to when the plant dies.
     *
     * @param type of plant
     * @param column position in grid
     * @param row position in grid
     */
    public void plantInGarden(TowerType type, int row, int column) {
        Tower newTower = towerFactory.CreateTower(type, row, column);
        newTower.addDeathListener(this);
        towerMatrices[row][column] = newTower;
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

        int row = floor(deadTower.getRow());
        int column = floor(deadTower.getColumn());

        removeFromGarden(row, column);
    }

    public boolean isTileEmpty(int row, int column) {
        boolean isEmpty = towerMatrices[row][column] == null;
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
