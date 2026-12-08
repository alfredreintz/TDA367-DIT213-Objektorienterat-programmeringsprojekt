package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.controller.RenderData;
import se.chalmers.grouop8.pvz.controller.RenderEntity;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;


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
    private TowerView towerView;
    private ProjectileView projectileView;

    private final SpriteBatch batch = new SpriteBatch();
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();

    private FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto-Regular.ttf"));
    private FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
    private BitmapFont hudFont;

    private final ShopView shopView;

    public GameView(Viewport viewport, int Cols, int Rows) {
        parameter.size = 120;
        hudFont = generator.generateFont(parameter);
        hudFont.setUseIntegerPositions(false);
        // hudFont = new BitmapFont();
        hudFont.getData().setScale(1f / 100f);
        generator.dispose();

        shopView = new ShopView(shapeRenderer, batch, hudFont, viewport);

        this.viewport = viewport;
        this.tileView = new TileView(shapeRenderer, Cols, Rows);
        this.enemyView = new EnemyView(batch);
        this.towerView = new TowerView(batch);
        this.projectileView = new ProjectileView(batch);
    }

    public ShopView getShopView() {
        return shopView;
    }

    public void render(RenderData renderData) {
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);   // ← nyckelraden
        Matrix4 matrix = batch.getProjectionMatrix().cpy();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        tileView.render();
        batch.setProjectionMatrix(matrix.cpy().scale(0.2f, 0.2f, 1));
        shopView.render();

        batch.setProjectionMatrix(viewport.getCamera().combined);
        for (RenderEntity entity : renderData.getEntities()) {
            switch (entity.getType()) {
                case MONSTER:
                    enemyView.render(entity);
                    break;

                case SHOOTINGTOWER:
                    towerView.render(entity);
                    break;

                case PROJECTILE:
                    projectileView.render(entity);
                    break;
            }
        }
    }
}
