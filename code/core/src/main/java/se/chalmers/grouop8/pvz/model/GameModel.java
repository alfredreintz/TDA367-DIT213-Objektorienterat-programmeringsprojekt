package se.chalmers.grouop8.pvz.model;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.util.ArrayList;

public class GameModel {
    private static final static Shop shop;
    static TileMap tileMap;
    static EnemyFactory enemyFact;
    static int savedColumns;
    static int savedRows;

    float spawnTimerCount = 10f;
    static int startingResources = 100;
    static final float spawnTimerThreshold = 15f;
    
    public GameModel(int columns, int rows) {
        savedColumns = columns;
        savedRows = rows;
        towers = new ArrayList<>();
        towers.add(TowerType.CrossbowTower);
        towers.add(TowerType.ProductionTower);
        shop = new Shop(towers, new Bank(startingResources));
        tileMap = new TileMap(columns, rows);
        enemyFact = new EnemyFactory();
        ArrayList<TowerType> towers = new ArrayList<>();

        for (TowerType type : TowerType.values()) {
            if (type != TowerType.ShootingTower) {
                towers.add(type);
            }
        }

        Bank bank = new Bank(100);
        shop = new Shop(towers, bank);
        tileMap = new TileMap(columns, rows, bank);
        tileMap.create();
        GameState.setGameState(MenuStates.MAINMENU);
    }

    public static TileMap getTileMap() {
        return tileMap;
    }

    public Shop getShop(){
        return shop;
    }

    public float getDelta() {
        return Gdx.graphics.getDeltaTime();
    }

    public static void loseReset() {
        towers = new ArrayList<>();
        towers.add(TowerType.CrossbowTower);
        towers.add(TowerType.ProductionTower);
        shop = new Shop(towers, new Bank(startingResources));
        enemyFact = new EnemyFactory();
        tileMap = new TileMap(savedColumns, savedRows);
    }

    /**
     * Updates every game tick and creates + updates all enemies.
     */
    public void update() {
        float delta = getDelta();
        shop.update(delta);
        tileMap.update(delta);
    }
}
