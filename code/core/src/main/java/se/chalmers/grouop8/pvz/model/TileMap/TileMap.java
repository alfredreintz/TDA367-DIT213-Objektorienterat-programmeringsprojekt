package se.chalmers.grouop8.pvz.model.TileMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.badlogic.gdx.math.MathUtils.floor;

import se.chalmers.grouop8.pvz.model.Bank;
import se.chalmers.grouop8.pvz.model.CollisionHandler;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.enemies.EnemyFactory;
import se.chalmers.grouop8.pvz.model.enemies.EnemyType;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathEvent;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathListener;
import se.chalmers.grouop8.pvz.model.events.TowerDeathEvent;
import se.chalmers.grouop8.pvz.model.events.TowerDeathListener;
import se.chalmers.grouop8.pvz.model.towers.ProductionTower;
import se.chalmers.grouop8.pvz.model.towers.Projectile;
import se.chalmers.grouop8.pvz.model.towers.Tower;

public class TileMap implements TowerDeathListener, EnemyDeathListener {

    private static Tower[][] tiles;
    private final int rows;
    private final int columns;

    private final CollisionHandler collisionHandler = new CollisionHandler();
    private final TowerRenderMapper towerMapper = new TowerRenderMapper();
    private final EnemyRenderMapper enemyMapper = new EnemyRenderMapper();
    private final ProjectileRenderMapper projMapper = new ProjectileRenderMapper();
    private final Bank bank;

    private float spawnTimerCount = 10f;
    private float spawnTimerThreshold = 15f;

    private ArrayList<Enemy> enemyList = new ArrayList<>();
    private ArrayList<Tower> towerList = new ArrayList<>();

    public TileMap(int columns, int rows, Bank bank) {
        if (bank == null){
            throw new IllegalArgumentException("Bank object can not be null");
        }

        if (columns <= 0 || rows <= 0){
            throw new IllegalArgumentException("Columns or rows need to be a positive integer");
        }

        tiles = new Tower[columns][rows];
        this.columns = columns;
        this.rows = rows;
        this.bank = bank;
    }

    public Tower[][] getTiles() {
        if (this.tiles != null){
            return tiles.clone();
        }
        else{
            return null;
        }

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

    public ArrayList<Enemy> getEnemyList() {
        return enemyList;
    }

    public ArrayList<Tower> getTowerList() {
        return towerList;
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

        if (x > this.columns || y > this.rows){
            throw new IllegalArgumentException("x or y - coordinates can not be outside of the tile map");
        }

        if (tower == null){
            throw new IllegalArgumentException("Tower object can not be null");
        }

        tiles[x][y] = tower;
        tower.addDeathListener(this);
        if (tower instanceof ProductionTower) {
            ((ProductionTower) tower).setProductionListener(bank);
        }
        return true;
    }

    /**
     * Remove a tower from a tile, i.e. set the value to null
     *
     * @param x the first index for the tile matrix
     * @param y the second index for the tile matris
     * @return true if a tower on an occupied square was removed
     */
    public boolean removeTower(int x, int y) {
        if (x < 0 || y < 0){
            return false;
        }
        if (x > this.columns || y > this.rows){
            return false;
        }
        boolean occupied = tiles[x][y] != null;
        tiles[x][y] = null;
        return occupied;
    }

    /**
     * The function get its position and prepares to remove the tower from the grid.
     *
     * @param event that triggers if a tower dies
     */
    @Override
    public void onTowerDestruction(TowerDeathEvent event) {
        Tower deadTower = event.getTower();

        int row = floor(deadTower.getRow());
        int column = floor(deadTower.getColumn());

        removeTower(column, row);
    }

    @Override
    public void onEnemyDeath(EnemyDeathEvent event) {
        Enemy deadEnemy = event.getEnemy();
        enemyList.remove(deadEnemy);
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
        if (delta < 0){
            throw new IllegalArgumentException("Delta-time can not be a negative number");
        }
        spawnTimerCount += delta;
        if (spawnTimerCount >= spawnTimerThreshold) {
            Random random = new Random();
            Enemy enemy = EnemyFactory.createEnemy(EnemyType.values()[random.nextInt(EnemyType.values().length)]);

            enemy.setDeathListener(this);
            enemyList.add(enemy);
            spawnTimerCount = 0f;

            // Decrementing spawnTimerThreshold to increace the enemy spawning frequency to a limit of eventual 1-per-5-seconds
            if (spawnTimerThreshold > 5) {
                spawnTimerThreshold -= 1f;
            }
        }

        for (Enemy enemy : enemyList) {
            enemy.update(delta);
        }

        towerList = new ArrayList<>();

        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                if (tiles[i][j] != null) {
                    towerList.add(tiles[i][j]);
                }
            }
        }
        collisionHandler.update(delta, towerList, (ArrayList<Enemy>) enemyList.clone());
    }

    /**
     * Creates a packaged RenderData with RenderEntities to parse over to the View
     * @return RenderData
     */
    public RenderData createRenderData() {
        ArrayList<RenderEntity> entities = new ArrayList<>();

        for (Enemy enemy : enemyList) {
            entities.add(enemyMapper.createEntity(enemy));
        }

        for (Tower tower : towerList) {
            entities.add(towerMapper.createEntity(tower));
            if (tower.hasProjectile()) {
                for (Projectile proj : tower.getProjectiles()) {
                    entities.add(projMapper.createEntity(proj));
                }
            }
        }

        return new RenderData(entities);
    }

    public boolean canPlaceTower(int clickedTileX, int clickedTileY) {
        return getTileValue(clickedTileX, clickedTileY) == null;
    }
}
