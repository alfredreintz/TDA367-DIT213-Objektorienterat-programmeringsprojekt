package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import se.chalmers.grouop8.pvz.controller.GameController;
import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.view.GameView;
import se.chalmers.grouop8.pvz.view.menus.MenuView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    GameView gameView;
    FitViewport viewport;
    GameModel model;
    GameController gameController;
    MenuView MenuView;

    @Override
    public void create() {
        viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        gameView = new GameView(viewport, ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS, model.getShop());
        gameController = new GameController(viewport, model.getTileMap(), model.getShop());
        MenuView = new MenuView(viewport);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0,0);
        viewport.apply();
        gameView.render(model.getTileMap().createRenderData());
        model.update();
        MenuStates gameState = GameState.getGameState();
        if (gameState != MenuStates.GAME) {
            MenuView.render(model.getDelta(), gameState);
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);   // true = (0, 0) hamnar nere till vänster
    }

    @Override
    public void dispose() {
        gameView.dispose();
    }
}
