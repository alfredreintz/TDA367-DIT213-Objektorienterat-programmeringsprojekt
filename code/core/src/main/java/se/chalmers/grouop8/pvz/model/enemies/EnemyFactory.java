package se.chalmers.grouop8.pvz.model.enemies;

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
    /**
    * Method for creating/spawning an enemy
    *
    * @param type Enemy type to spawn, based on the enemies existing in the enum EnemyType
    */
    public static Enemy createEnemy(EnemyType type) {
        final float offsetSlimeSpawnOutsideMap = 1f;

        switch (type) {
            case BASICSLIME:
                // Spawn a slime in a random row (between 0 and the HEIGHT_COLUMNS variable) and in the column outside of the bounds that we see
                // This is to make the slime walk into the map instead of spawning directly on it
                return new BasicSlime(ModelConfig.WIDTH_COLUMNS + offsetSlimeSpawnOutsideMap, (int)(Math.random() * ModelConfig.SPAWN_HEIGHT));

            case FATSLIME:
                return new FatSlime(ModelConfig.WIDTH_COLUMNS + offsetSlimeSpawnOutsideMap, (int)(Math.random() * ModelConfig.SPAWN_HEIGHT));

            case FASTSLIME:
                return new FastSlime(ModelConfig.WIDTH_COLUMNS + offsetSlimeSpawnOutsideMap, (int)(Math.random() * ModelConfig.SPAWN_HEIGHT));

            case SHIFTINGSLIME:
                return new ShiftingSlime(ModelConfig.WIDTH_COLUMNS + offsetSlimeSpawnOutsideMap, (int)(Math.random() * ModelConfig.SPAWN_HEIGHT));

            default:
                throw new IllegalArgumentException("This is not a valid enemy type");
        }
    }
}
