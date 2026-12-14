package se.chalmers.grouop8.pvz.controller;

import java.util.ArrayList;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.plants.Projectile;
import se.chalmers.grouop8.pvz.model.plants.ShootingTower;
import se.chalmers.grouop8.pvz.model.plants.Tower;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

import se.chalmers.grouop8.pvz.model.plants.TowerType;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;

import java.util.ArrayList;

public class TileMapController extends InputAdapter {
    private final Viewport viewport;
    private final Vector2 mouseVec;
    MenuStates state;

    private float mouseX;
    private float mouseY;

    private TileMap tileMap;
    private Shop shop;
    private int clickedTileX;
    private int clickedTileY;

    public TileMapController(Viewport viewport, TileMap tileMap, Shop shop){
        this.viewport = viewport;
        this.mouseVec = new Vector2();
        this.tileMap = tileMap;
        this.player = player;
        this.shootingTower = new ShootingTower(0,0, 0);
    }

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
        this.shop = shop;
    }

    /**
     *
     - @param screenX
     - @param screenY
     - @param pointer
     - @param button
     - @returns true if left click has been pressed, otherwise false
     */
    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        // Put in a gamestate check for the purpose of not allowing one to place towers in the main and lose menus
        // Alternative is to create a new inputadapter and use that instead depeding on the game state, ran into some issues trying that out however so this is the easier and quicker fix
        if (button == Input.Buttons.LEFT && GameState.getGameState() == MenuStates.GAME) {
            mouseVec.set(screenX, screenY);
            viewport.unproject(mouseVec);

            mouseX = mouseVec.x;
            mouseY = mouseVec.y;

            if (!shop.isShopOpen() &&  mouseX > 0 && mouseY > 0 && mouseX < ModelConfig.WIDTH_COLUMNS && mouseY < ModelConfig.SPAWN_HEIGHT){
                // flooredCoordinates[0] represents X, flooredCoordinates[1] represents Y
                Integer[] flooredCoordinates = tileMap.findTile(mouseX,mouseY);
                clickedTileX = flooredCoordinates[0];
                clickedTileY = flooredCoordinates[1];

                shop.openShop(clickedTileX, clickedTileY);

            }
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
            else{
                shop.closeShop();
            }

            return true;
        }
        return false;
    }
}
