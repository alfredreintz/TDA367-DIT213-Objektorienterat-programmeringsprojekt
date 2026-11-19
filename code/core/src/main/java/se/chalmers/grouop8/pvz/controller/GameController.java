package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Gdx;

/**
 * Main controller class for the game
 * <p>
 *     Used in combination with other controllers makes the game interactable
 * </p>
 */
public class GameController {
    ShopController shopController;
    public GameController(ShopController shopController) {
        this.shopController = shopController;
        Gdx.input.setInputProcessor(shopController);
    }

}
