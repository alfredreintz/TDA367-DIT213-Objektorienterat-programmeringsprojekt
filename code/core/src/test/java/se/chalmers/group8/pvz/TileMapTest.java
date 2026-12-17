package se.chalmers.group8.pvz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.Bank;
import se.chalmers.grouop8.pvz.model.TileMap.RenderData;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.enemies.BasicSlime;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.towers.CrossbowTower;
import se.chalmers.grouop8.pvz.model.towers.Tower;
import se.chalmers.grouop8.pvz.model.towers.TowerFactory;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import static org.junit.jupiter.api.Assertions.*;

public class TileMapTest {
    private TileMap tileMap;

    @BeforeEach
    void setUp() {
        tileMap = new TileMap(8, 5, new Bank(100));
    }

    @Test
    void cantModifyTilesListFromGetter() {
        Tower[][] tileList = tileMap.getTiles();
        assertNotNull(tileList);

        tileList[0][0] = TowerFactory.CreateTower(TowerType.CannonTower, 0, 0);
        assertNotSame(tileList, tileMap.getTiles());
    }

    @Test
    void canPlaceAndRemoveTower() {
        Tower tower = TowerFactory.CreateTower(TowerType.CannonTower, 0, 0);

        assertTrue(tileMap.placeTower(2, 3, tower));
        assertSame(tower, tileMap.getTileValue(2, 3));

        // Removing towers
        assertTrue(tileMap.removeTower(2, 3));
        assertNull(tileMap.getTileValue(2, 3));
        assertFalse(tileMap.removeTower(2, 3));
    }

    @Test
    void cantPlaceTowersOnOccupiedTile(){
        Tower tower = TowerFactory.CreateTower(TowerType.CannonTower, 0, 0);
        tileMap.placeTower(2, 3, tower);

        Tower secondTower = TowerFactory.CreateTower(TowerType.CannonTower, 0, 0);
        assertFalse(tileMap.placeTower(2, 3, secondTower));
    }

    @Test
    void findTileFloorsCoordinates() {
        Integer[] coords = tileMap.findTile(3.9f, 2.1f);
        assertTrue(coords[0] == 3 && coords[1] == 2);
    }

    @Test
    void createRenderDataWithEmptyListsReturnsEmptyRenderData() {
        RenderData result = tileMap.createRenderData();
        assertNotNull(result);
        assertTrue(result.getEntities().isEmpty());
    }

    @Test
    void createRenderDataIncludesEnemies() {
        tileMap.update(10f);

        RenderData result = tileMap.createRenderData();
        assertEquals(1, result.getEntities().size());

    }
}

