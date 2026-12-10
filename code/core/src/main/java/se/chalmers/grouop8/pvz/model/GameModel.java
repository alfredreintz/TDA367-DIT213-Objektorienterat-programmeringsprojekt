package se.chalmers.grouop8.pvz.model;

import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.TileMap.RenderData;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.monsters.EnemyType;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;

public class GameModel {
    Player player;
    static TileMap tileMap;
    EnemyFactory enemyFact;
    float spawnTimerCount = 10f;
    static final float spawnTimerThreshold = 15f;

    public GameModel() {
        player = new Player(100);
        tileMap = new TileMap(ModelConfig.WIDTH_COLUMNS, ModelConfig.SPAWN_HEIGHT);
        enemyFact = new EnemyFactory();
        tileMap.create();
    }

    public static TileMap getTileMap() {
        return tileMap;
    }

    public Player getPlayer(){
        return player;
    }

    /**
     * Updates every game tick and creates + updates all enemies.
     */
    public void update() {
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        tileMap.update(delta);
        spawnTimerCount += delta;
        if (spawnTimerCount >= spawnTimerThreshold) {
            enemyFact.createEnemy(EnemyType.BASICSLIME);
            spawnTimerCount = 0f;
        }
        enemyFact.updateEnemies();
    }
}
