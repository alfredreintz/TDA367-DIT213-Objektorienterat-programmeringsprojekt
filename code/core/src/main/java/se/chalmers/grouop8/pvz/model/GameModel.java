package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.monsters.EnemyType;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;
import se.chalmers.grouop8.pvz.model.plants.ShootingTower;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

public class GameModel {
    Player player;
    static TileMap tileMap; // TODO: Check if this can be static, currently changed for accessing tileinfo in EnemyFactory
    EnemyFactory enemyFact;
    float spawnTimerCount = 10f;
    static final float spawnTimerThreshold = 15f;

    public GameModel(int columns, int rows) {
        player = new Player(0);
        tileMap = new TileMap(8, 6);
        enemyFact = new EnemyFactory();
        tileMap.create();
        // enemyFact.createEnemy(EnemyType.BASICZOMBIE); // Initial zombie spawn, can be removed when a pattern or update() based spawn is implemented
        // enemyFact.createEnemy(EnemyType.BASICZOMBIE, 3, 2);
        // enemyFact.createEnemy(EnemyType.BASICZOMBIE, 5, 2);
    }
    
    public static TileMap getTileMap() {
        // System.out.println(tileMap);
        return tileMap;
    }
    
    public Player getPlayer(){
        return player;
    }
    
    public void update() {
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        tileMap.update(delta);
        // TODO: Add enemy spawning based on delta time OR design a pattern of enemy spawning
        spawnTimerCount += delta;
        if (spawnTimerCount >= spawnTimerThreshold) {
            enemyFact.createEnemy(EnemyType.BASICZOMBIE);
            spawnTimerCount = 0f;
        }
        enemyFact.updateEnemies();
    }
}
