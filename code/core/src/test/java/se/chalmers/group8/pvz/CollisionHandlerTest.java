package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.CollisionHandler;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.towers.Tower;
import se.chalmers.grouop8.pvz.model.towers.TowerFactory;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.util.ArrayList;

public class CollisionHandlerTest {
    CollisionHandler collisionHandler = new CollisionHandler();
    ArrayList<Tower> towerList = new ArrayList<>();
    ArrayList<Enemy> enemyList = new ArrayList<>();

    @Test
    void collides() {
        towerList.add(TowerFactory.CreateTower(TowerType.CrossbowTower, 0 ,0));


    }
}
