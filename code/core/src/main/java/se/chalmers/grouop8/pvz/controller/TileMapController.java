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
    private ShootingTower shootingTower;
    private int clickedTileX;
    private int clickedTileY;

    public TileMapController(Viewport viewport, TileMap tileMap, Shop shop){
        this.viewport = viewport;
        this.mouseVec = new Vector2();
        this.tileMap = tileMap;
        this.shop = shop;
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
        if (button == Input.Buttons.LEFT){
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
