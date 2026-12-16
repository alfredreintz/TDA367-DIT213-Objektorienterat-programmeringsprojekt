
package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.towers.*;

import static org.junit.jupiter.api.Assertions.*;

class TowerFactoryTest {

    @Test
    void createsCrossbowTower() {
        Tower tower = TowerFactory.CreateTower(
            TowerType.CrossbowTower, 2, 3);

        assertInstanceOf(CrossbowTower.class, tower);
    }

    @Test
    void createsCannonTower() {
        Tower tower = TowerFactory.CreateTower(
            TowerType.CannonTower, 2, 3);

        assertInstanceOf(CannonTower.class, tower);
    }

    @Test
    void createsProductionTower() {
        Tower tower = TowerFactory.CreateTower(
            TowerType.ProductionTower, 2, 3);

        assertInstanceOf(ProductionTower.class, tower);
    }

    @Test
    void crossbowHasCorrectPosition() {
        Tower tower = TowerFactory.CreateTower(
            TowerType.CrossbowTower, 2, 3);

        assertEquals(2f, tower.getColumn());
        assertEquals(3f, tower.getRow());
    }
}
