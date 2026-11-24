package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.*;
import se.chalmers.grouop8.pvz.model.monsters.BasicZombie;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.garden.Garden;


/**
 * Main view class of the game
 * <p>
 *     Used to initialize all views in the game, and delegate view methods
 * </p>
 */
public class GameView {
    private final Garden garden;
    private Viewport viewport;

    private final SpriteBatch batch = new SpriteBatch();
    private final BitmapFont hudFont = new BitmapFont();
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();
    private final ShopView shopView = new ShopView(shapeRenderer, batch, hudFont);

    public GameView(Viewport viewport, Garden garden) {
        this.garden = garden;
        this.viewport = viewport;

    }

    public void render() {
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);   // ← nyckelraden
        renderGarden();
        shopView.render();
    }

    private void renderGarden() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.RED);

        Integer[] dimensions = garden.getDimensions();
        Integer numCols = dimensions[0];
        Integer numRows = dimensions[1];

        for (int i = 0; i <= numCols; i++) {
            shapeRenderer.line(i, 0,i, numRows);
        }
        for (int i = 0; i <= numRows; i++) {
            shapeRenderer.line(0,  i, numCols, i);
        }
        shapeRenderer.end();
    }
}
