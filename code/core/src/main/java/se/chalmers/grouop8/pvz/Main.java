package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.utils.viewport.FitViewport;
import se.chalmers.grouop8.pvz.controller.GameController;
import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.view.GameView;
import se.chalmers.grouop8.pvz.model.monsters.*;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    GameView gameView;
    FitViewport viewport;
    GameModel model;
    GameController gameController;

    @Override
    public void create() {
        viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        model = new GameModel(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        gameView = new GameView(viewport, ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        gameController = new GameController(viewport, GameModel.getTileMap(), model.getPlayer());

        //Observer patterns
        model.getPlayer().subscribe(gameView.getShopView());
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0,0);
        viewport.apply();
        gameView.render(gameController.getRenderData());
        model.update();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);   // true = (0, 0) hamnar nere till vänster
    }

    @Override
    public void dispose() {

    }
}
