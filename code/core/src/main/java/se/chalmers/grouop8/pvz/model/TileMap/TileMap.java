package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.Bank;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathEvent;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathListener;
import se.chalmers.grouop8.pvz.model.events.TowerDeathEvent;
import se.chalmers.grouop8.pvz.model.events.TowerDeathListener;
import se.chalmers.grouop8.pvz.model.CollisionHandler;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.enemies.EnemyFactory;
import se.chalmers.grouop8.pvz.model.enemies.EnemyType;
import se.chalmers.grouop8.pvz.model.towers.ProductionTower;
import se.chalmers.grouop8.pvz.model.towers.Projectile;
import se.chalmers.grouop8.pvz.model.towers.Tower;

import java.util.ArrayList;
import java.util.Random;

import static com.badlogic.gdx.math.MathUtils.floor;

public class TileMap implements TowerDeathListener, EnemyDeathListener {

    private Tower[][] tiles;
    private int rows;
    private int columns;

    private final CollisionHandler collisionHandler = new CollisionHandler();
    private final TowerRenderMapper towerMapper = new TowerRenderMapper();
    private final EnemyRenderMapper enemyMapper = new EnemyRenderMapper();
    private final ProjectileRenderMapper projMapper = new ProjectileRenderMapper();
    private final Bank bank;

    float spawnTimerCount = 10f;
    static final float spawnTimerThreshold = 15f;

    ArrayList<Enemy> enemyList = new ArrayList<>();
    ArrayList<Tower> towerList = new ArrayList<>();

    public TileMap(int columns, int rows, Bank bank) {
        this.columns = columns;
        this.rows = rows;
        this.bank = bank;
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
        boolean occupied = false;
        if(tiles[x][y] != null){
            occupied = true;
        }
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
        spawnTimerCount += delta;
        if (spawnTimerCount >= spawnTimerThreshold) {
            Random random = new Random();
            Enemy enemy = EnemyFactory.createEnemy(EnemyType.values()[random.nextInt(EnemyType.values().length)]);
            enemy.setDeathListener(this);
            enemyList.add(enemy);
            spawnTimerCount = 0f;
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

        collisionHandler.update(delta, towerList, enemyList);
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
}
