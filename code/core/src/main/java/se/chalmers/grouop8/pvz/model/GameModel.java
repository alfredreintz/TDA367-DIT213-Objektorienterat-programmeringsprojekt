package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.RenderData;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.monsters.EnemyType;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameModel {
    private ArrayList<TowerType> towers;
    private Shop shop;
    static TileMap tileMap;
    EnemyFactory enemyFact;
    float spawnTimerCount = 10f;
    static final float spawnTimerThreshold = 15f;


    public GameModel(int columns, int rows) {
        towers = new ArrayList<>();
        towers.add(TowerType.CrossbowTower);
        towers.add(TowerType.ProductionTower);
        shop = new Shop(towers, new Bank(100));
        tileMap = new TileMap(columns, rows);
        enemyFact = new EnemyFactory();
        tileMap.create();
    }

    public static TileMap getTileMap() {
        return tileMap;
    }

    public Shop getShop(){
        return shop;
    }

    /**
     * Updates every game tick and creates + updates all enemies.
     */
    public void update() {
        float delta = Gdx.graphics.getDeltaTime();
        shop.update(delta);
        tileMap.update(delta);
        spawnTimerCount += delta;
        if (spawnTimerCount >= spawnTimerThreshold) {
            enemyFact.createEnemy(EnemyType.BASICSLIME);
            spawnTimerCount = 0f;
        }
        enemyFact.updateEnemies();
    }
}
