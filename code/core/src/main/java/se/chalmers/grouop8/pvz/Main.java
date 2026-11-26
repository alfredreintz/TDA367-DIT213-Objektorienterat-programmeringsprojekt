package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.utils.viewport.FitViewport;
import se.chalmers.grouop8.pvz.controller.GameController;
import se.chalmers.grouop8.pvz.model.*;
import se.chalmers.grouop8.pvz.model.plants.TowerFactory;
import se.chalmers.grouop8.pvz.model.plants.TowerType;
import se.chalmers.grouop8.pvz.view.*;
import se.chalmers.grouop8.pvz.model.monsters.*;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    Game game;
    GameView gameView;
    FitViewport viewport;
    GameModel model;
    GameController gameController;
    EnemyView enemyView;

    @Override
    public void create() {
        game = new Game(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        model = new GameModel();
        model.create();
        model.getTileMap().placeTower(2, 2, TowerFactory.CreatePlant(TowerType.ShootingPlant, 0, 0));
        gameView = new GameView(viewport, model.getTileMap(), enemyView);
        gameController = new GameController(viewport, model.getTileMap(), model.getPlayer());


        //Observer patterns
        model.getPlayer().subscribe(gameView.getShopView());
    };

    @Override
    public void render() {
        // float delta = Gdx.graphics.getDeltaTime();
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
