package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;

/**
 * Main controller class for the game
 * <p>
 *     Used in combination with other controllers makes the game interactable
 * </p>
 */
public class GameController {
    private final TileMapController tileMapController;
    private final TileMap tileMap;

    public GameController(Viewport viewport, TileMap tileMap, Shop shop) {
        this.tileMap = tileMap;
        this.tileMapController = new TileMapController(viewport, tileMap, shop);
        Gdx.input.setInputProcessor(tileMapController);
    }

    public RenderData getRenderData() {
        return tileMapController.getRenderData();
    }
}
