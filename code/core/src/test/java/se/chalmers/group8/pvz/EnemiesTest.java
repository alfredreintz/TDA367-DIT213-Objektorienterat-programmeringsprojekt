package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.enemies.EnemyFactory;
import se.chalmers.grouop8.pvz.model.enemies.EnemyType;
import se.chalmers.grouop8.pvz.model.enemies.FastSlime;
import static org.junit.jupiter.api.Assertions.*;


public class EnemiesTest {

    @Test
    void fastSlimeIsFasterThanAllSlimes(){
        Enemy fastSlime = EnemyFactory.createEnemy(EnemyType.FASTSLIME);
        Enemy basicSlime = EnemyFactory.createEnemy(EnemyType.BASICSLIME);
        Enemy fatSlime = EnemyFactory.createEnemy(EnemyType.FATSLIME);

        assertTrue(fastSlime.getMovementSpeed() > basicSlime.getMovementSpeed());
        assertTrue(fastSlime.getMovementSpeed() > fatSlime.getMovementSpeed());
    }



}
