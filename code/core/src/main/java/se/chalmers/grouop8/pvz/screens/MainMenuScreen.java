package se.chalmers.grouop8.pvz.screens;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import se.chalmers.grouop8.pvz.model.ModelConfig;

public class MainMenuScreen extends ScreenAdapter {

	private FitViewport viewport;
  	private SpriteBatch batch;
    private BitmapFont font;
	 
	@Override
	public void show() {
		viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        batch = new SpriteBatch();    
        font = new BitmapFont();
		font.setColor(Color.RED);
	}

    @Override
    public void render(float delta) {
		ScreenUtils.clear(0, 0, 0,0);
        batch.begin();
        font.draw(batch, "Hello World", 200, 200);
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
		viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
		batch.dispose();
        font.dispose();
	}
}