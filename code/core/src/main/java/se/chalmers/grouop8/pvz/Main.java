package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import se.chalmers.grouop8.pvz.controller.GameController;
import se.chalmers.grouop8.pvz.model.Plant;
import se.chalmers.grouop8.pvz.view.GameView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    SpriteBatch batch;
    FitViewport viewport;

    private GameView gameView;
    private GameController gameController;

    private Plant plant;

    @Override
    public void create() {
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 6);

        plant = new Plant(100, 100);

        gameView = new GameView();
        gameController = new GameController(plant);
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        ScreenUtils.clear(0, 0, 0,0);
        batch.begin();
        batch.end();

        gameController.update(delta);
        gameView.render(plant);
    }

    @Override
    public void dispose() {
        batch.dispose();
        gameView.dispose();
    }
}
