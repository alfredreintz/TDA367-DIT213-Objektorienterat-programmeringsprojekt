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
    }

    public TileMap getTileMap() {
        return tileMap;
    }

    public static int getStartingResources() {
        return startingResources;
    }

    public Shop getShop(){
        return shop;
    }

    public float getDelta() {
        return Gdx.graphics.getDeltaTime();
    }

    /**
     * Method for resetting the game model.
     * Resets the map and bank, removing all towers and all enemies.
     */
    public static void reset() {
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
        if (GameState.getGameState() == MenuStates.GAME) {
            float delta = getDelta();
            getShop().update(delta);
            tileMap.update(delta);
        } else {
            getShop().closeShop(); // A bit of a hacky solution, goal is to close shop when not in game state. A weakness of the state based system
        }
    }

    /**
     * Overloaded version of method above for the sake of testing.
     */
    public void update(float delta) {
        if (GameState.getGameState() == MenuStates.GAME) {
            getShop().update(delta);
            tileMap.update(delta);
        }
    }
}
