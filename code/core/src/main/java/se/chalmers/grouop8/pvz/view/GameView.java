package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.*;
import se.chalmers.grouop8.pvz.model.monsters.BasicZombie;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.garden.Garden;


/**
 * Main view class of the game
 * <p>
 *     Used to initialize all views in the game, and delegate view methods
 * </p>
 */
public class GameView {
    private Viewport viewport;
    private TileView tileView;
    private EnemyView enemyView;

    private final SpriteBatch batch = new SpriteBatch();
    private final BitmapFont hudFont = new BitmapFont();
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();

    public ShopView getShopView() {
        return shopView;
    }

    private final ShopView shopView = new ShopView(shapeRenderer, batch, hudFont);

    public GameView(Viewport viewport, TileMap tileMap, EnemyView enemyView) {
        this.viewport = viewport;
        this.tileView = new TileView(shapeRenderer, tileMap);
        this.enemyView = new EnemyView(shapeRenderer);
    }

    public void render() {
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);   // ← nyckelraden
        shopView.render();
        tileView.render();
        enemyView.render();
    }


}
