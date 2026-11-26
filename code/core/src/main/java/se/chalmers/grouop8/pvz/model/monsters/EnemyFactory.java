package se.chalmers.grouop8.pvz.model.monsters;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.ModelConfig;

public class EnemyFactory {
    Enemy enemy;
    private static ArrayList<Enemy> spawnedEnemies = new ArrayList<Enemy>(); // Enemy storage, contains all enemies that the factory creates for looping purposes

    public Enemy createEnemy(EnemyType type) {
        // TODO: Add appropriate error handling, especially if enemy wave patterns are not implemented
        switch (type) {
            case BASICZOMBIE:
                // Spawn a basic zombie in a random row (between 0 and the HEIGHT_COLUMNS variable) and in the column outside of the bounds that we see
                // This is to make the zombie walk into the map instead of spawning directly on it 
                enemy = new BasicZombie((int)(Math.random() * ModelConfig.HEIGHT_COLUMNS), ModelConfig.WIDTH_COLUMNS + 1f); // Testa runt med spawn
                break;
        }
        spawnedEnemies.add(enemy);
        return enemy;
    }

    public static List<Enemy> getEnemyStorage() {
        return spawnedEnemies;
    }

    // Interface for factory to update position/status of all enemies
    public void updateEnemies() {
        for (Enemy enemies : spawnedEnemies) {
            enemies.update(Gdx.graphics.getDeltaTime());
        }
    }
}
