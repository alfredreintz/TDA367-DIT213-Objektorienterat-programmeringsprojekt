package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;

import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;
import se.chalmers.grouop8.pvz.model.monsters.EnemyType;

public class GameModel {
    Player player;
    static TileMap tileMap;
    EnemyFactory enemyFact;
    float spawnTimerCount = 10f;
    static final float spawnTimerThreshold = 15f;
    
    public GameModel(int columns, int rows) {
        player = new Player(100);
        tileMap = new TileMap(ModelConfig.WIDTH_COLUMNS, ModelConfig.SPAWN_HEIGHT);
        enemyFact = new EnemyFactory();
        tileMap.create();
        GameState.setGameState(MenuStates.MAINMENU);
    }

    public static TileMap getTileMap() {
        return tileMap;
    } 

    public Player getPlayer(){
        return player;
    }

    public float getDelta() {
        return Gdx.graphics.getDeltaTime();
    }

    public void update() {
        float delta = getDelta();
        player.update(delta);
        tileMap.update(delta);
        spawnTimerCount += delta;
        if (spawnTimerCount >= spawnTimerThreshold) {
            enemyFact.createEnemy(EnemyType.BASICSLIME);
            spawnTimerCount = 0f;
        }   enemyFact.updateEnemies();
    }
}
