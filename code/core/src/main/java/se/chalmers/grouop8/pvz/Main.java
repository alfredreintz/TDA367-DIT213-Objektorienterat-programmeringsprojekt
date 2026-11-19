package se.chalmers.grouop8.pvz;

import se.chalmers.grouop8.pvz.model.*;
import se.chalmers.grouop8.pvz.screens.*;
import se.chalmers.grouop8.pvz.view.*;
import se.chalmers.grouop8.pvz.model.monsters.*;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    Game game;
    GameView gameView;
    GameModel model;
    BasicZombie zombie;

    @Override
    public void create() {
        game = new Game(8, 6);
        //viewport = new FitViewport(8, 6);
        zombie = new BasicZombie(800f, 500f);
        gameView = new GameView(game.getGarden(), zombie);
        model = new GameModel();
        model.create();

    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        ScreenUtils.clear(0, 0, 0,0);
        gameView.render();
        model.update();
        zombie.update(delta);
    }

    @Override
    public void dispose() {

    }
}
