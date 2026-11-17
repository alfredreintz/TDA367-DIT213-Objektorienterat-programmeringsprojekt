package se.chalmers.grouop8.pvz;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    SpriteBatch batch;
    FitViewport viewport;


    @Override
    public void create() {
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 6);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0,0);
        batch.begin();
        view.update();
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
