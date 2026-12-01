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
            case BASICZOMBIE:
                // Spawn a basic zombie in a random row (between 0 and the HEIGHT_COLUMNS variable) and in the column outside of the bounds that we see
                // This is to make the zombie walk into the map instead of spawning directly on it 
                enemy = new BasicZombie(ModelConfig.WIDTH_COLUMNS + 1f, (int)(Math.random() * ModelConfig.HEIGHT_COLUMNS - 1f));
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
        // Overloaded method if one wants to spawn zombie at specific location
        // TODO: Add error handling for out of bounds spawns
        switch (type) {
            case BASICZOMBIE:
                enemy = new BasicZombie(xPos, yPos);
                break;
        }
        spawnedEnemies.add(enemy);
        return enemy;
    }

    /**
    * Method for applying the update() method on all currently spawned/existing enemies
    */
    // Interface for factory to update position/status of all enemies
    public void updateEnemies() {
        for (Enemy enemies : spawnedEnemies) {
            enemies.update(Gdx.graphics.getDeltaTime());

            // Only do collision checks while enemies are on the board, avoids out-of-bounds exceptions with the tilemap check
            // if (enemies.getX() < ModelConfig.WIDTH_COLUMNS && enemies.getY() < ModelConfig.HEIGHT_COLUMNS
                // && enemies.getX() >= 0) {
                // TODO: Add logic that ensures that enemies attack if an appropriate collision is detected
                // collisionCheck(enemies);
                // tileCheck(enemies);
            // }
        }
    }
}
