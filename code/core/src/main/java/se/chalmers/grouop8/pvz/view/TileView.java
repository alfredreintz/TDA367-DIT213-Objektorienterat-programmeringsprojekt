package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;
import org.w3c.dom.Text;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;

public class TileView {
    SpriteBatch batch;


    private int numCols;
    private int numRows;
    private Texture backgroundTexture;
    private Viewport viewport;

    public TileView(SpriteBatch batch, Viewport viewport, int numCols, int numRows) {
        this.batch = batch;
        this.viewport = viewport;
        this.numCols = numCols;
        this.numRows = numRows;

        this.backgroundTexture = new Texture("background.png");
    }

    public void render() {
        batch.begin();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.draw(backgroundTexture, 0, 0, 16, 8);
        batch.end();
    }
}
