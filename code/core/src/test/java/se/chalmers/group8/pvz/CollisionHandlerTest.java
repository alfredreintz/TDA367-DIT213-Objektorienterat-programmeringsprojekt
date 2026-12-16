package se.chalmers.group8.pvz;

import com.sun.security.jgss.GSSUtil;
import org.junit.jupiter.api.Test;

import se.chalmers.grouop8.pvz.model.CollisionHandler;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.enemies.EnemyFactory;
import se.chalmers.grouop8.pvz.model.enemies.EnemyType;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathEvent;
import se.chalmers.grouop8.pvz.model.events.EnemyDeathListener;
import se.chalmers.grouop8.pvz.model.events.TowerDeathEvent;
import se.chalmers.grouop8.pvz.model.events.TowerDeathListener;
import se.chalmers.grouop8.pvz.model.towers.*;

import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class CollisionHandlerTest implements TowerDeathListener, EnemyDeathListener {
    CollisionHandler collisionHandler = new CollisionHandler();
    ArrayList<Tower> towerList = new ArrayList<>();
    ArrayList<Enemy> enemyList = new ArrayList<>();

    @Test
    void collides() {
        enemyList.add(EnemyFactory.createEnemy(EnemyType.BASICSLIME));
        towerList.add(TowerFactory.CreateTower(TowerType.CrossbowTower, enemyList.get(0).getX() ,enemyList.get(0).getY()));

        collisionHandler.update(100f, towerList, enemyList);
        assertEquals(75, towerList.get(0).getHealth());

        towerList.get(0).addProjectile(new Cannonball(enemyList.get(0).getX(), enemyList.get(0).getY(), 1, 1));
        enemyList.get(0).setDeathListener(this);

        collisionHandler.update(1f, towerList, enemyList);

        assertEquals(49, enemyList.get(0).getHealth());
    }

    @Test
    void notCollides() {
        enemyList.add(EnemyFactory.createEnemy(EnemyType.BASICSLIME));
        towerList.add(TowerFactory.CreateTower(TowerType.CrossbowTower, 0,0));


        collisionHandler.update(100f, towerList, enemyList);
        assertEquals(100, towerList.get(0).getHealth());

        towerList.get(0).addProjectile(new Cannonball(0, 0, 1, 1));
        enemyList.get(0).setDeathListener(this);

        collisionHandler.update(1f, towerList, enemyList);

        assertEquals(50, enemyList.get(0).getHealth());
    }

    @Test
    void enemyDiesFromTowerProjectile() {
        enemyList.add(EnemyFactory.createEnemy(EnemyType.BASICSLIME));
        towerList.add(TowerFactory.CreateTower(TowerType.CrossbowTower, enemyList.get(0).getX() ,enemyList.get(0).getY()));

        towerList.get(0).addProjectile(new Cannonball(enemyList.get(0).getX(), enemyList.get(0).getY(), 100, 1));
        enemyList.get(0).setDeathListener(this);

        collisionHandler.update(1f, towerList, enemyList);

        assertTrue(enemyList.isEmpty());
    }

    @Test
    void towerDiesFromEnemy() {
        enemyList.add(EnemyFactory.createEnemy(EnemyType.BASICSLIME));
        towerList.add(TowerFactory.CreateTower(TowerType.CrossbowTower, enemyList.get(0).getX() ,enemyList.get(0).getY()));

        for (int i = 0; i < 5; i++) {
            collisionHandler.update(100f, towerList, enemyList);
            System.out.println(towerList.get(0).getHealth());
        }

        assertTrue(towerList.get(0).getHealth() == 0);
    }

    @Override
    public void onEnemyDeath(EnemyDeathEvent event) {}

    @Override
    public void onTowerDestruction(TowerDeathEvent tower) {}
}
