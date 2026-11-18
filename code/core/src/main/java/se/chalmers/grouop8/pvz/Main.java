package se.chalmers.grouop8.pvz;

import se.chalmers.grouop8.pvz.model.*;
import se.chalmers.grouop8.pvz.screens.*;
import se.chalmers.grouop8.pvz.view.*;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    Game game;
    GameView gameView;
    GameModel model;

    @Override
    public void create() {
        game = new Game(8, 6);
        //viewport = new FitViewport(8, 6);
        gameView = new GameView(game.getGarden());
        model = new GameModel();
        model.create();

    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0,0);
<<<<<<< HEAD
        batch.begin();
        view.update();
        batch.end();
=======
        gameView.render();
        model.update();
>>>>>>> main
    }

    @Override
    public void dispose() {

    }
}
