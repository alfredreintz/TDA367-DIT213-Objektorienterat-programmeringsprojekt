package se.chalmers.grouop8.pvz.model.monsters;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.Gdx;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.GameModel;

public class EnemyFactory {
    Enemy enemy;
    private static ArrayList<Enemy> spawnedEnemies = new ArrayList<Enemy>(); // Enemy storage, contains all enemies that the factory creates for looping purposes

    public static List<Enemy> getSpawnedEnemies() {
        return spawnedEnemies;
    }
    
    public Enemy createEnemy(EnemyType type) {
        // TODO: Add appropriate error handling, especially if enemy wave patterns are not implemented
        switch (type) {
            case BASICZOMBIE:
                // Spawn a basic zombie in a random row (between 0 and the HEIGHT_COLUMNS variable) and in the column outside of the bounds that we see
                // This is to make the zombie walk into the map instead of spawning directly on it 
                enemy = new BasicZombie(ModelConfig.WIDTH_COLUMNS + 1f, (int)(Math.random() * ModelConfig.HEIGHT_COLUMNS));
                break;
        }
        spawnedEnemies.add(enemy);
        return enemy;
    }

    // TODO: Add error handling for out of bounds spawns
    // Overloaded method if one wants to spawn zombie at specific location
    public Enemy createEnemy(EnemyType type, float xPos, float yPos) {
        switch (type) {
            case BASICZOMBIE:
                enemy = new BasicZombie(xPos, yPos);
                break;
        }
        spawnedEnemies.add(enemy);
        return enemy;
    }

    // TODO: Finalize this method by checking in with how plants and their projectiles handle their collision
    // Theoretical solution is to loop over all plants and all enemies and check if any hitbox is colliding
    // Can be done easily with projectiles as well, as long as they are objects with hitboxes
    // public boolean collisionCheck(Enemy enemy) {
    //     for (int i = 0; i < spawnedEnemies.size(); i++) {
    //         for (int j = i + 1; j < spawnedEnemies.size(); j++){
    //             if (spawnedEnemies.get(i).getHitBox().overlaps(spawnedEnemies.get(j).getHitBox())) {
    //                 System.out.println("Hitbox collision!");
    //             }
    //         }
    //     }

    //     return true;
    // }

    // Interface for factory to update position/status of all enemies
    public void updateEnemies() {
        for (Enemy enemies : spawnedEnemies) {

            // Only do collision checks while enemies are on the board, avoids out-of-bounds exceptions with the tilemap check
            if (enemies.getX() < ModelConfig.WIDTH_COLUMNS && enemies.getY() < ModelConfig.HEIGHT_COLUMNS
                && enemies.getX() >= 0) {
                // TODO: Add logic that ensures that enemies attack if an appropriate collision is detected
                // collisionCheck(enemies);
                // tileCheck(enemies);
            }
            enemies.update(Gdx.graphics.getDeltaTime());
        }
    }
}
