package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.plants.TowerType;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;

/**
 * Handles mouse input on the tile map, including opening the shop,
 * placing towers, and removing existing towers.
 */
public class TileMapController extends InputAdapter {
    private final Viewport viewport;
    private final Vector2 mouseVec;

    private float mouseX;
    private float mouseY;

    private TileMap tileMap;
    private Shop shop;
    private int clickedTileX;
    private int clickedTileY;

    /**
     * Creates a new controller for the tile map.
     *
     * @param viewport the viewport used to unproject screen coordinates into world coordinates
     * @param tileMap  the tile map where towers are placed and removed
     * @param shop     the shop that manages tower purchases and player resources
     */
    public TileMapController(Viewport viewport, TileMap tileMap, Shop shop) {
        this.viewport = viewport;
        this.mouseVec = new Vector2();
        this.tileMap = tileMap;
        this.shop = shop;
    }

    /**
     * Handles mouse button presses on the board. Left-clicking opens the shop or buys and
     * places a selected tower; right-clicking removes a tower and refunds resources.
     *
     * @param screenX the x-coordinate of the click on screen in pixels
     * @param screenY the y-coordinate of the click on screen in pixels
     * @param pointer the pointer ID (mainly used for touch input)
     * @param button  the mouse button that was pressed (e.g., left or right)
     * @return {@code true} if a left click was handled, {@code false} otherwise
     */
    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button == Input.Buttons.LEFT) {
            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;
            // Checks for if the shop is closed
            if (!shop.isShopOpen() && mouseX > 0 && mouseY > 0 && mouseX < ModelConfig.WIDTH_COLUMNS && mouseY < ModelConfig.SPAWN_HEIGHT) {
                // flooredCoordinates[0] represents X, flooredCoordinates[1] represents Y
                Integer[] flooredCoordinates = tileMap.findTile(mouseX, mouseY);
                clickedTileX = flooredCoordinates[0];
                clickedTileY = flooredCoordinates[1];

                shop.openShop(clickedTileX, clickedTileY);

            // Checks for if the shop is open, and check for mouse clicks within the shop.
            } else if (shop.isShopOpen() && mouseX > shop.getShopColumn() && mouseY < shop.getShopRow() + 1 && mouseY > shop.getShopRow() && mouseX < shop.getShopColumn() + shop.getAvailableTowers().size()) {
                Integer[] flooredCoordinates = tileMap.findTile(mouseX, mouseY);
                int mouseIntX = flooredCoordinates[0];

                TowerType clickedTower = shop.getAvailableTowers().get(mouseIntX - shop.getShopColumn());
                if (shop.buyTower(clickedTower)) {
                    tileMap.placeTower(
                        clickedTileX,
                        clickedTileY,
                        TowerFactory.CreateTower(clickedTower, clickedTileX, clickedTileY)
                    );
                    shop.closeShop();
                }
            } else {
                shop.closeShop();
            }

            return true;
        // Deleting towers with right click
        } else if (button == Input.Buttons.RIGHT) {
            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;

            Integer[] flooredCoordinates = tileMap.findTile(mouseX, mouseY);
            int mouseIntX = flooredCoordinates[0];
            int mouseIntY = flooredCoordinates[1];

            if (tileMap.removeTower(mouseIntX, mouseIntY)) {
                shop.addResources(25);
            }
        }

        return false;
    }
}
