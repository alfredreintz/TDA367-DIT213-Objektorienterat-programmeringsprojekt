package se.chalmers.group8.pvz;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import se.chalmers.grouop8.pvz.model.Bank;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.towers.TowerFactory;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class ShopTest {
    Shop shop = new Shop(new ArrayList<>(), new Bank(100));


    @Test
    void ShopOpen() {
        shop.openShop(0, 0);
        assertTrue(shop.isShopOpen());
    }


}
