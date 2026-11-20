package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.view.ShopView;

/**
 * Controller of the shop
 * <p>
 *     Used to make it possible to interact with the shop in the game
 * </p>
 */
public class ShopController extends InputAdapter {
    private final Shop shopModel;

    public ShopController(Shop shopModel) {
        this.shopModel = shopModel;
    }

    // This is a temporary method, soon to be replaced by pointer detection
    @Override
    public boolean keyDown(int keyCode) {
        if (keyCode == Input.Keys.NUM_1) {
            shopModel.buyPlant(0);
            return true;
        }
        return false;
    }
}
