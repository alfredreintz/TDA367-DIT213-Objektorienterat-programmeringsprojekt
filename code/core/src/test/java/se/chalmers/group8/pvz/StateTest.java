package se.chalmers.group8.pvz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.towers.Tower;
import se.chalmers.grouop8.pvz.model.towers.TowerFactory;
import se.chalmers.grouop8.pvz.model.towers.TowerType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the states
 */
public class StateTest {

    private GameModel model;

    @BeforeEach
    void setUp() {
        model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
    }

    @Test
    void slimesDoNotSpawnOutsideOfGameState(){
        GameState.setGameState(MenuStates.MAINMENU);

        for (int x = 0; x < 100; x++) {
            model.update(1f);
        }

        assertTrue(model.getTileMap().getEnemyList().isEmpty());
    }

    @Test
    void slimesSpawnInsideOfGameState(){
        GameState.setGameState(MenuStates.GAME);

        for (int x = 0; x < 100; x++) {
            model.update(1f);
        }

        assertFalse(model.getTileMap().getEnemyList().isEmpty());
    }

    @Test
    void slimesUpdateInsideOfGameState(){
        GameState.setGameState(MenuStates.GAME);
        
        for (int x = 0; x < 20; x++) {
            model.update(1f);
        }

        float firstXPos = model.getTileMap().getEnemyList().getFirst().getX();

        for (int x = 0; x < 20; x++) {
            model.update(1f);
        }

        float secondXPos = model.getTileMap().getEnemyList().getFirst().getX();        

        assertNotEquals(secondXPos, firstXPos);
    }

    @Test
    void noSlimesAfterReset(){
        GameState.setGameState(MenuStates.GAME);
        
        for (int x = 0; x < 20; x++) {
            model.update(1f);
        }

        // Two asserts to ensure that what is tested is the changing of gamestates
        assertTrue(!model.getTileMap().getEnemyList().isEmpty());
        // Executes reset
        GameState.setGameState(MenuStates.MAINMENU);

        assertTrue(model.getTileMap().getEnemyList().isEmpty());
    }

    @Test
    void noTowersAfterReset(){
        GameState.setGameState(MenuStates.GAME);

        Tower tower = TowerFactory.CreateTower(
            TowerType.CrossbowTower, 2, 3);
        
        model.getTileMap().placeTower(2, 3, tower);

        // Towers get added to the model's towerlist on updates
        model.update(1f);

        // Two asserts to ensure that what is tested is the changing of gamestates        
        assertTrue(!model.getTileMap().getTowerList().isEmpty());

        GameState.setGameState(MenuStates.MAINMENU);
        
        assertTrue(model.getTileMap().getTowerList().isEmpty());
    }

    @Test
    void resourcesDoNotUpdateOutsideOfGameState(){
        GameState.setGameState(MenuStates.MAINMENU);

        for (int x = 0; x < 100; x++) {
            model.update(1f);
        }

        assertEquals(model.getShop().getBank().getResources(), model.getStartingResources());
    }

    @Test
    void resourcesResetUponGameReset(){
        GameState.setGameState(MenuStates.GAME);

        for (int x = 0; x < 100; x++) {
            model.update(1f);
        }

        int beforeResetResources = model.getShop().getBank().getResources();

        GameState.setGameState(MenuStates.MAINMENU);

        int afterResetResources = model.getShop().getBank().getResources();

        assertTrue((beforeResetResources != afterResetResources) && (afterResetResources == model.getStartingResources()));
    }


}
