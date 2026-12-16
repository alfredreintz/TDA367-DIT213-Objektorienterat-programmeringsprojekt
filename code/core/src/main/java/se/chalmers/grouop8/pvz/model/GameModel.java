package se.chalmers.grouop8.pvz.model;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;

import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

public class GameModel {
    private static Shop shop;
    private static TileMap tileMap;
    private static int savedColumns;
    private static int savedRows;

    private static int startingResources = 100;
    
    public GameModel(int columns, int rows) {
        savedColumns = columns;
        savedRows = rows;
        ArrayList<TowerType> towers = new ArrayList<>();

        for (TowerType type : TowerType.values()) {
            if (type != TowerType.ShootingTower) {
                towers.add(type);
            }
        }
        Bank bank = new Bank(startingResources);
        shop = new Shop(towers, bank);
        tileMap = new TileMap(columns, rows, bank);
        GameState.setGameState(MenuStates.MAINMENU);
    }

    public static TileMap getTileMap() {
        return tileMap;
    }

    public Shop getShop(){
        return shop;
    }

    public float getDelta() {
        return Gdx.graphics.getDeltaTime();
    }

    public static void loseReset() {
        GameState.setGameState(MenuStates.LOSEMENU);
        ArrayList<TowerType> towers = new ArrayList<>();

        for (TowerType type : TowerType.values()) {
            if (type != TowerType.ShootingTower) {
                towers.add(type);
            }
        }
        Bank bank = new Bank(startingResources);
        shop = new Shop(towers, new Bank(startingResources));
        tileMap = new TileMap(savedColumns, savedRows, bank);
    }

    /**
     * Updates every game tick and creates + updates all enemies.
     */
    public void update() {
        float delta = getDelta();
        shop.update(delta);
        tileMap.update(delta);
    }
}
