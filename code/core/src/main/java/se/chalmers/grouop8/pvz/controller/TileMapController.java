package se.chalmers.grouop8.pvz.controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.towers.TowerFactory;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

public class TileMapController extends InputAdapter {
    /**
     * The column the shop is placed in (the column of its first tower slot) when the player
     * clicks on the right half of the board. The shop box then covers columns 2-5 on an
     * 8-column board, so it never ends up outside the screen.
     */
    private static final int RIGHT_HALF_SHOP_COLUMN = 3;

    private final Viewport viewport;
    private final Vector2 mouseVec;

    private final TileMap tileMap;
    private final Shop shop;
    private int clickedTileX;
    private int clickedTileY;

    public TileMapController(Viewport viewport, TileMap tileMap, Shop shop){
        this.viewport = viewport;
        this.mouseVec = new Vector2();
        this.tileMap = tileMap;
        this.shop = shop;
    }

    /**
     * Handles space button press in the main and lose menus
     * If in main menu, go over to the game, if in lose menu go over to the main menu
     *
     * @param keycode The key that was pressed. Upon it being space, execute the logic
     * @return {@code true} if a space was processed in one of the correct menus, {@code false} otherwise
     */
    @Override
    public boolean keyDown (int keycode) {
        // For the main- and lose menus, asks for space to progress state
        if (keycode == Input.Keys.SPACE) switch (GameState.getGameState()) {
            case GAME:
                return false;
            case MAINMENU:
                GameState.setGameState(MenuStates.GAME);
                return true;
            case LOSEMENU:
                GameState.setGameState(MenuStates.MAINMENU);
                return true;
        }
        return false;
    }

    /**
     * Handles mouse button presses on the board. Left-clicking opens the shop or buys and
     * places a selected tower. If the click is on the right half of the board, the shop is opened
     * at a fixed x position (still on the row above the clicked tile); right-clicking removes a tower and refunds resources.
     *
     * @param screenX the x-coordinate of the click on screen in pixels
     * @param screenY the y-coordinate of the click on screen in pixels
     * @param pointer the pointer ID (mainly used for touch input)
     * @param button  the mouse button that was pressed (e.g., left or right)
     * @return {@code true} if a left or right click was handled, {@code false} otherwise
     */
    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        // Put in a gamestate check for the purpose of not allowing one to place towers in the main and lose menus
        // Alternative is to create a new inputadapter and use that instead depeding on the game state, ran into some issues trying that out however so this is the easier and quicker fix
        float mouseX;
        float mouseY;
        if (button == Input.Buttons.LEFT && GameState.getGameState() == MenuStates.GAME) {
            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;

            // Checks for opening the shop
            if (!shop.isShopOpen() && clickedOnTileMap(mouseX, mouseY)){
                // flooredCoordinates[0] represents X, flooredCoordinates[1] represents Y
                Integer[] flooredCoordinates = tileMap.findTile(mouseX, mouseY);
                clickedTileX = flooredCoordinates[0];
                clickedTileY = flooredCoordinates[1];


                int shopColumn = clickedTileX;
                // ensures the shop always fits by placing it on a pre determined x-position
                if (clickedOnRightHalf(mouseX)) {
                    shopColumn = RIGHT_HALF_SHOP_COLUMN;
                }
                shop.openShop(shopColumn, clickedTileY);

            }
            // Checks for clicks within the shop when the shop is open
            else if(shop.isShopOpen() && clickedInShop(mouseX, mouseY)){
                Integer[] flooredCoordinates = tileMap.findTile(mouseX, mouseY);
                int mouseIntX = flooredCoordinates[0];

                TowerType clickedTower = shop.getAvailableTowers().get(mouseIntX - shop.getShopColumn());
                if (tileMap.canPlaceTower(clickedTileX, clickedTileY)){
                    if (shop.buyTower(clickedTower)){
                        tileMap.placeTower(
                            clickedTileX,
                            clickedTileY,
                            TowerFactory.CreateTower(clickedTower, clickedTileX, clickedTileY)
                        );

                        shop.closeShop();
                    }


                }
            }
            else{
                shop.closeShop();
            }


            return true;
            // Deleting towers with right click
        } else if (button == Input.Buttons.RIGHT) {

            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;
            if (clickedOnTileMap(mouseX, mouseY)){
                Integer[] flooredCoordinates = tileMap.findTile(mouseX, mouseY);
                int mouseIntX = flooredCoordinates[0];
                int mouseIntY = flooredCoordinates[1];

                if (tileMap.removeTower(mouseIntX, mouseIntY)) {
                    shop.addResources(shop.getTowerSellValue());
                }
                return true;
            }


        }
        return false;
    }

    private boolean clickedOnTileMap(float mouseX, float mouseY){
        return (mouseX > 0 && mouseY > 0 && mouseX < ModelConfig.WIDTH_COLUMNS && mouseY < ModelConfig.SPAWN_HEIGHT);
    }

    private boolean clickedOnRightHalf(float mouseX){
        return mouseX >= ModelConfig.WIDTH_COLUMNS / 2f;
    }

    private boolean clickedInShop(float mouseX, float mouseY){
        return (mouseX > shop.getShopColumn() && mouseY < shop.getShopRow()+1 && mouseY > shop.getShopRow() && mouseX < shop.getShopColumn()+shop.getAvailableTowers().size());
    }
}
