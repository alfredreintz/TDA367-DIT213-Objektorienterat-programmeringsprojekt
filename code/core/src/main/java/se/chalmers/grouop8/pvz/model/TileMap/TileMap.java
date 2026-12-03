package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.TowerDeathEvent;
import se.chalmers.grouop8.pvz.model.TowerDeathListener;
import se.chalmers.grouop8.pvz.model.TowerHandler;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;
import se.chalmers.grouop8.pvz.model.plants.Tower;

import java.util.ArrayList;
import java.util.List;

import static com.badlogic.gdx.math.MathUtils.floor;

public class TileMap implements TowerDeathListener {

    private Tower[][] tiles;
    private int rows;
    private int columns;

    private final TowerHandler towerHandler = new TowerHandler();

    ArrayList<Tower> towerList = new ArrayList<>();

    public TileMap(int columns, int rows) {
        this.columns = columns;
        this.rows = rows;
    }

    public Tower[][] getTiles() {
        return tiles.clone();
    }

    /**
     *
     * The create method, which initializes the grid
     *
     *
     */
    public void create() {
        tiles = new Tower[columns][rows];
    }

    /**
     * Maps coordinates to a tile
     *
     * @param x the first index for the tile matrix
     * @param y the second index for the tile matris
     * @return null if no tower is in the tile, return Tower otherwise
     */
    public Tower getTileValue(int x, int y) {
        return tiles[x][y];
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    /**
     * Put a Tower object into the tiles hashmap
     *
     * @param x     the first index for the tile matrix
     * @param y     the second index for the tile matris
     * @param tower is the tower to be placed in the tile
     * @return true if a tower was put in the tile, otherwise it is already occupied, return false
     */
    public boolean placeTower(int x, int y, Tower tower) {
        if (tiles[x][y] != null) {
            return false;
        }

        tiles[x][y] = tower;
        tower.addDeathListener(this);
        return true;
    }

    /**
     * Remove a tower from a tile, i.e. set the value to null
     *
     * @param x the first index for the tile matrix
     * @param y the second index for the tile matris
     */
    public void removeTower(int x, int y) {
        tiles[x][y] = null;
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

        removeTower(row, column);
    }

    /**
     * Takes an x and y position and floors it in order to
     * find the corresponding starting x,y value for a tile
     *
     * @param x The x value
     * @param y The y value
     * @return An array of two integers, the floored floats.
     */
    public Integer[] findTile(float x, float y) {
        return new Integer[]{(int) (Math.floor(x)), (int) Math.floor(y)};
    }

    public void update(float delta) {
        towerList = new ArrayList<>();

        for (int i = 0; i < columns - 1; i++) {
            for (int j = 0; j < rows - 1; j++) {
                if (tiles[i][j] != null) {
                    towerList.add(tiles[i][j]);
                }
            }
        }

        towerHandler.update(delta, towerList, EnemyFactory.getSpawnedEnemies());
    }

    public ArrayList<Tower> getTowers() {
        return towerList;
    }

    public List<Enemy> getEnemies() {
        return EnemyFactory.getSpawnedEnemies();
    }
}
