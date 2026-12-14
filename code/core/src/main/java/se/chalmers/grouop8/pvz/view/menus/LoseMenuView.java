package se.chalmers.grouop8.pvz.view.menus;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import se.chalmers.grouop8.pvz.model.ModelConfig;

public class LoseMenuView extends ScreenAdapter {
	// private FitViewport viewport;
  	private SpriteBatch batch;
    private BitmapFont font;
	 
	// @Override
	// public void show() {
	//     viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
    //     batch = new SpriteBatch();    
    //     font = new BitmapFont();
	//     font.setColor(Color.RED);
	// }

    public LoseMenuView(){
	    // viewport = new FitViewport(ModelConfig.WIDTH_COLUMNS, ModelConfig.HEIGHT_COLUMNS);
        batch = new SpriteBatch();    
        font = new BitmapFont();
	    font.setColor(Color.RED);
    }
    // TODO: double check the draw methods

    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0,0);
        batch.begin();
        font.draw(batch, "You Lost!", Gdx.graphics.getWidth()*.25f, Gdx.graphics.getHeight() * .75f);
        font.draw(batch, "Press space to go back to main menu.", Gdx.graphics.getWidth()*.25f, Gdx.graphics.getHeight() * .25f);
        batch.end();
    }

    // @Override
    // public void resize(int width, int height) {
	// 	viewport.update(width, height, true);
    // }

    // @Override
    // public void dispose() {
	// 	batch.dispose();
    //     font.dispose();
	// }
}
