package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.*;
import se.chalmers.grouop8.pvz.screens.*;
import se.chalmers.grouop8.pvz.view.*;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.utils.ScreenUtils;

import javax.swing.*;
import javax.swing.text.View;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    Game game;
    GameView gameView;
    FitViewport viewport;
    GameModel model;

    @Override
    public void create() {
        game = new Game(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        gameView = new GameView(viewport, game.getGarden());
        model = new GameModel();
        model.create();

    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0,0);
        viewport.apply();
        gameView.render();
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
