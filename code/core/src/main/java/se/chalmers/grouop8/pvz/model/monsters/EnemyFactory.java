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

    // Not sure if this is needed, currently a bit of an ugly solution
    // Useful for checking any info on the current tile and can handle plant interactions with it but projectiles are not covered here
    public Tower tileCheck(Enemy enemy) {
        // Can be refactored to only return the line under, for now keeping in the rest for clarity and testing 
        Tower tileInfo = GameModel.getTileMap().getTileValue((int)Math.floor(enemy.getX()), (int)Math.floor(enemy.getY()));

        if (tileInfo != null) {
            System.out.println("Collision detected");
        }
        return tileInfo;
    }

    // TODO: Finalize this method by checking in with how plants and their projectiles handle their collision
    // Theoretical solution is to loop over all plants and all enemies and check if any hitbox is colliding
    // Can be done easily with projectiles as well, as long as they are objects with hitboxes
    public boolean collisionCheck(Enemy enemy) {
        // for (Enemy enemies : spawnedEnemies) {
            // for (Towers towers : spawnedTowers)
        // }

        return true;
    }

    // Interface for factory to update position/status of all enemies
    public void updateEnemies() {
        for (Enemy enemies : spawnedEnemies) {
            // Only do collision checks while enemies are on the board, avoids out-of-bounds exceptions with the tilemap check
            if (enemy.getX() < ModelConfig.WIDTH_COLUMNS && enemy.getY() < ModelConfig.HEIGHT_COLUMNS) {
                // TODO: Add logic that ensures that enemies attack if an appropriate collision is detected
                collisionCheck(enemies);
                tileCheck(enemies);
            }
            enemies.update(Gdx.graphics.getDeltaTime());
        }
    }
}
