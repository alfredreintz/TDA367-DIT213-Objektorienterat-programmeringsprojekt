package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.viewport.Viewport;

/**
 * Main controller class for the game
 * <p>
 *     Used in combination with other controllers makes the game interactable
 * </p>
 */
public class GameController {
    private final TileMapController tileMapController;

    public GameController(Viewport viewport) {
        this.tileMapController = new TileMapController(viewport);
        Gdx.input.setInputProcessor(tileMapController);
    }

}
