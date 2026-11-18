package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import se.chalmers.grouop8.pvz.model.GameModel;
import se.chalmers.grouop8.pvz.model.Player;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    SpriteBatch batch;
    FitViewport viewport;
    Player player;
    GameModel model;


    @Override
    public void create() {
        model = new GameModel();
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 6);
        player = new Player(0);
        model.create();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0,0);
        batch.begin();
        batch.end();

        Gdx.app.setLogLevel(Application.LOG_DEBUG);

        model.update();

    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
