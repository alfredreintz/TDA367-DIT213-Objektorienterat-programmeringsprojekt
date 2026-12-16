package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import se.chalmers.grouop8.pvz.model.Bank;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.towers.ProductionTower;
import se.chalmers.grouop8.pvz.model.towers.Tower;
import se.chalmers.grouop8.pvz.model.towers.TowerFactory;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ShopBankTest {
    Bank bank = new Bank(100);
    Shop shop = new Shop(new ArrayList<>(List.of(
        TowerType.ProductionTower, TowerType.CrossbowTower, TowerType.ProductionTower
    )), bank);

    @Test
    void shopOpen() {
        shop.openShop(0, 0);
        assertTrue(shop.isShopOpen());
        shop.closeShop();
        assertFalse(shop.isShopOpen());

        shop.openShop(0, 0);
        assertEquals(1, shop.getShopColumn());
        assertEquals(1, shop.getShopRow());
    }

    @Test
    void resourceAdded() {
        shop.addResources(100);
        assertEquals(200, bank.getResources());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -2, -3, Integer.MIN_VALUE})
    void shopColAndRowNotNegative(int invalid) {
        assertThrows(IllegalArgumentException.class, () -> shop.setShopColumn(invalid));
        assertThrows(IllegalArgumentException.class, () -> shop.setShopRow(invalid));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, Integer.MAX_VALUE})
    void shopColAndRowIncreases(int valid) {
        shop.setShopRow(valid);
        shop.setShopColumn(valid);
        assertEquals(valid, shop.getShopColumn());
        assertEquals(valid, shop.getShopRow());
    }

    @Test
    void shopClosed() {
        shop.closeShop();
        assertFalse(shop.isShopOpen());
    }

    @Test
    void nullTowerThrowsError() {
        assertThrows(IllegalArgumentException.class, () -> shop.buyTower(null));
    }

    @Test
    void resourcesDecreaseWhenTowerBought() {
        shop.buyTower(TowerType.ProductionTower);
        assertEquals(50, shop.getResourceAmount());
    }

    @Test
    void canNotBuyTowerWithLowResources() {
        for (int i = 0; i < 100; i++) {
            shop.buyTower(TowerType.ProductionTower);
        }

        assertEquals(0, bank.getResources());
    }

    @Test
    void onlyBuyableTowersAreReturned() {
        shop.buyTower(TowerType.ProductionTower);
        shop.buyTower(TowerType.ProductionTower);

        assertEquals(new ArrayList<>(), shop.getBuyableTowers());
    }

    @Test
    void bankUpdates() {
        assertTrue(bank.update(10f));
        assertFalse(bank.update(1f));
        assertEquals(125, bank.getResources());
    }
}
