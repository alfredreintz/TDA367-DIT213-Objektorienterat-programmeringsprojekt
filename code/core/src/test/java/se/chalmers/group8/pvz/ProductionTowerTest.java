
package se.chalmers.group8.pvz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.Bank;
import se.chalmers.grouop8.pvz.model.events.ResourceProducedEvent;
import se.chalmers.grouop8.pvz.model.events.ResourceProducedListener;
import se.chalmers.grouop8.pvz.model.towers.*;

import static org.junit.jupiter.api.Assertions.*;

class ProductionTowerTest {

    private ProductionTower tower;
    private Bank listener;

    @BeforeEach
    void setUp() {
        tower = new ProductionTower(2, 3, 50);
        listener = new Bank(100);
        tower.setProductionListener(listener);
    }

    @Test
    void constructorSetsTowerType() {
        assertEquals(TowerType.ProductionTower, tower.getType());
    }

    @Test
    void checkIfResourceProduced() {
        tower.update(10f);

        assertTrue(listener.getResources() > 100);
    }
}
