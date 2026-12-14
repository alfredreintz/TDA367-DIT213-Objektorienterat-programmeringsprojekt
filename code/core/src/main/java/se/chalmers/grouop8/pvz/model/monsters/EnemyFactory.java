package se.chalmers.grouop8.pvz.model.monsters;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.ModelConfig;

/**
 * Enemy factory used for creating and managing enemies on the map
 *
 * <p>
 * Used for applying logic to all enemies, creating them, storing them and potentially updating all of them
 * </p>
 *
 */
public class EnemyFactory {
    Enemy enemy;
    private static ArrayList<Enemy> spawnedEnemies = new ArrayList<Enemy>(); // Enemy storage, contains all enemies that the factory creates for looping purposes

    public static List<Enemy> getSpawnedEnemies() {
        return spawnedEnemies;
    }

    /**
    * Method for creating/spawning an enemy
    *
    * @param type Enemy type to spawn, based on the enemies existing in the enum EnemyType
    */
    public Enemy createEnemy(EnemyType type) {
        // TODO: Add appropriate error handling, especially if enemy wave patterns are not implemented
        switch (type) {
            case BASICSLIME:
                // Spawn a basic slime in a random row (between 0 and the HEIGHT_COLUMNS variable) and in the column outside of the bounds that we see
                // This is to make the slime walk into the map instead of spawning directly on it
                enemy = new BasicSlime(ModelConfig.WIDTH_COLUMNS + 1f, (int)(Math.random() * ModelConfig.SPAWN_HEIGHT));
                break;

            case FATSLIME:
                enemy = new FatSlime(ModelConfig.WIDTH_COLUMNS + 1f, (int)(Math.random() * ModelConfig.SPAWN_HEIGHT));
                break;

            case FASTSLIME:
                enemy = new FastSlime(ModelConfig.WIDTH_COLUMNS + 1f, (int)(Math.random() * ModelConfig.SPAWN_HEIGHT));
                break;
        }
        spawnedEnemies.add(enemy);
        return enemy;
    }

    /**
    * Method for creating/spawning an enemy on a specific tile/coordinate
    *
    * @param type Enemy type to spawn, based on the enemies existing in the enum EnemyType
    * @param xPos Tile X-coordinate to spawn enemy on
    * @param yPos Tile Y-coordinate to spawn enemy on
    */
    public Enemy createEnemy(EnemyType type, float xPos, float yPos) {
        // Overloaded method if one wants to spawn slime at specific location
        // TODO: Add error handling for out of bounds spawns
        switch (type) {
            case BASICSLIME:
                enemy = new BasicSlime(xPos, yPos);
                break;
        }
        spawnedEnemies.add(enemy);
        return enemy;
    }

    /**
    * Method for applying the update() method on all currently spawned/existing enemies and cleaning up any enemies that have died (0 or less health)
    */
    public void updateEnemies() {
        for (int index = spawnedEnemies.size() - 1; index >= 0; index--) {
            if (spawnedEnemies.get(index).isDead) {
                spawnedEnemies.remove(spawnedEnemies.get(index));
                continue;
            }
            spawnedEnemies.get(index).update(Gdx.graphics.getDeltaTime());
        }
    }
}
