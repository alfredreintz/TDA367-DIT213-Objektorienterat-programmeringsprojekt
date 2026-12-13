package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.Bank;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.plants.*;

import java.util.ArrayList;

public class TileMapController extends InputAdapter {
    private final Viewport viewport;
    private final Vector2 mouseVec;

    private float mouseX;
    private float mouseY;

    private TileMap tileMap;
    private Shop shop;
    private int clickedTileX; // A class variable to save the X position of a clicked tile
    private int clickedTileY; // A class variable to save the Y position of a clicked tile

    /**
     * Creates a new {@code TileMapController} instance.
     *
     * @param viewport the viewport used to unproject screen coordinates into world coordinates
     * @param tileMap  the tile map model containing towers and enemies
     * @param shop     the shop model handling tower purchases
     */
    public TileMapController(Viewport viewport, TileMap tileMap, Shop shop){
        this.viewport = viewport;
        this.mouseVec = new Vector2();
        this.tileMap = tileMap;
        this.shop = shop;
    }

    /**
     * Collects active entities (enemies, towers, and projectiles) from {@link TileMap}
     * and wraps them in a {@link RenderData} object for rendering.
     *
     * @return a {@link RenderData} instance containing positions and render types for active entities
     */
    public RenderData getRenderData() {
        ArrayList<RenderEntity> entities = new ArrayList<>();

        for (Enemy enemy : tileMap.getEnemies()) {
            entities.add(new RenderEntity(enemy.getX(), enemy.getY(), RenderType.MONSTER));
        }

        for (Tower tower : tileMap.getTowers()) {
            entities.add(new RenderEntity(tower.getColumn(), tower.getRow(), RenderType.SHOOTINGTOWER));
            if (tower.hasProjectile()) {
                for (Projectile proj : tower.getProjectiles()) {
                    entities.add(new RenderEntity(proj.getColumn(), proj.getRow(), RenderType.PROJECTILE));
                }
            }
        }

        return new RenderData(entities);
    }

    /**
     * Handles mouse clicks and touch presses on the screen.
     * <p>
     * On a left click, coordinates are converted to world space. If the shop is closed and the click
     * falls within the playable map bounds, the shop opens at the clicked tile. If the shop is open
     * and the click lands on an available tower, it attempts to buy and place the tower. Clicking
     * elsewhere closes the shop.
     * </p>
     *
     * @param screenX X coordinate in screen pixels
     * @param screenY Y coordinate in screen pixels
     * @param pointer pointer ID for multi-touch or mouse input
     * @param button  mouse button pressed (see {@link Input.Buttons})
     * @return {@code true} if a left click was handled, {@code false} otherwise
     */
    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button == Input.Buttons.LEFT){
            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;

            // Checks for opening the shop
            if (!shop.isShopOpen() &&  mouseX > 0 && mouseY > 0 && mouseX < ModelConfig.WIDTH_COLUMNS && mouseY < ModelConfig.SPAWN_HEIGHT){
                // flooredCoordinates[0] represents X, flooredCoordinates[1] represents Y
                Integer[] flooredCoordinates = tileMap.findTile(mouseX,mouseY);
                clickedTileX = flooredCoordinates[0];
                clickedTileY = flooredCoordinates[1];

                shop.openShop(clickedTileX, clickedTileY);

            }
            // Checks for clicking each item within the shop once the shop is open
            else if(shop.isShopOpen() && mouseX > shop.getShopColumn() && mouseY < shop.getShopRow()+1 && mouseY > shop.getShopRow() && mouseX < shop.getShopColumn()+shop.getAvailableTowers().size()){
                Integer[] flooredCoordinates = tileMap.findTile(mouseX,mouseY);
                int mouseIntX = flooredCoordinates[0];

                TowerType clickedTower = shop.getAvailableTowers().get(mouseIntX - shop.getShopColumn());
                if (shop.buyTower(clickedTower)){
                    tileMap.placeTower(
                        clickedTileX,
                        clickedTileY,
                        TowerFactory.CreateTower(clickedTower, clickedTileX, clickedTileY)
                    );
                    shop.closeShop();
                }
            }
            // Closing the shop in the case you click elsewhere
            else{
                shop.closeShop();
            }

            return true;
        }
        return false;
    }
}
