package se.chalmers.grouop8.pvz.model;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;

import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;
import se.chalmers.grouop8.pvz.model.monsters.EnemyType;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

public class GameModel {
    private static ArrayList<TowerType> towers;
    private static Shop shop;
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
        spawnTimerCount += delta;
        // Can arguably be moved to the enemy factory, but can also be argued that the current game model in large should handle the spawning intervals
        // For the sake of this project, this is most likely fine
        if (spawnTimerCount >= spawnTimerThreshold) {
            enemyFact.createEnemy(EnemyType.BASICSLIME);
            spawnTimerCount = 0f;
        }   enemyFact.updateEnemies();
    }
}
