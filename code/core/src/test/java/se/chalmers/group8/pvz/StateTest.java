package se.chalmers.group8.pvz;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.Gdx;

import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.enemies.Enemy;
import se.chalmers.grouop8.pvz.model.enemies.EnemyFactory;
import se.chalmers.grouop8.pvz.model.enemies.EnemyType;


/**
 * Tests for the states
 */
public class StateTest {

    @Test
    void slimesDoNotUpdateOutsideOfGameState(){
        GameModel model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        Enemy basicSlime = EnemyFactory.createEnemy(EnemyType.BASICSLIME);
        float firstXPos = basicSlime.getX();

        for (int x = 0; x < 100; x++) {
            model.update();
        }
        // try {
        //     Thread.sleep(2000);
        // } catch (InterruptedException ex) {}

        float secondXPos = basicSlime.getX();        

        assertTrue(secondXPos == firstXPos);
    }

    @Test
    void slimesUpdateInsideOfGameState(){
        GameModel model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        GameState.setGameState(MenuStates.GAME);
        Enemy basicSlime = EnemyFactory.createEnemy(EnemyType.BASICSLIME);
        float firstXPos = basicSlime.getX();

        for (int x = 0; x < 100; x++) {
            model.update();
        }

        float secondXPos = basicSlime.getX();        

        assertTrue(secondXPos != firstXPos);
    }

    @Test
    void noEnemiesAfterReset(){
        GameModel model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        GameState.setGameState(MenuStates.GAME);
        // Enemy basicSlime = EnemyFactory.createEnemy(EnemyType.BASICSLIME)
        model.getTileMap().update(Gdx.graphics.getDeltaTime());
        // GameState.setGameState(MenuStates.MAINMENU);

        assertTrue(model.getTileMap().getEnemyList().isEmpty());
    }

    @Test
    void noTowersAfterReset(){
        GameModel model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        GameState.setGameState(MenuStates.GAME);
        Enemy basicSlime = EnemyFactory.createEnemy(EnemyType.BASICSLIME);
        GameState.setGameState(MenuStates.MAINMENU);

        assertTrue(model.getTileMap().getEnemyList().isEmpty());
    }

}
