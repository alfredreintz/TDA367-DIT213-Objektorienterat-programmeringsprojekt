package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.viewport.Viewport;

import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.tilemap.RenderData;
import se.chalmers.grouop8.pvz.model.tilemap.RenderEntity;

import java.util.ArrayList;


/**
 * Main view class of the game
 * <p>
 *     Used to initialize all views in the game, and delegate view methods
 * </p>
 */
public class GameView implements Disposeable{
    private final Viewport viewport;
    private final TileView tileView;
    private final EnemyView enemyView;
    private final TowerView towerView;
    private final ProjectileView projectileView;

    private final SpriteBatch batch = new SpriteBatch();
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();
    private final ArrayList<Disposeable> disposables = new ArrayList<>();

    private final ShopView shopView;

    public GameView(Viewport viewport, int Cols, int Rows, Shop shop) {
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        parameter.size = 20;
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto-Regular.ttf"));
        BitmapFont resourcesFont = generator.generateFont(parameter);
        resourcesFont.setUseIntegerPositions(false);
        resourcesFont.getData().setScale(1f / 100f);

        parameter.size = 15;
        BitmapFont towerResourcesxFont = generator.generateFont(parameter);
        towerResourcesxFont.setUseIntegerPositions(false);
        towerResourcesxFont.getData().setScale(1f / 100f);

        parameter.size = 30;
        BitmapFont resourceIconFont = generator.generateFont(parameter);
        resourceIconFont.setUseIntegerPositions(false);
        resourceIconFont.getData().setScale(1f / 100f);

        generator.dispose();

        shopView = new ShopView(batch, resourcesFont, towerResourcesxFont, resourceIconFont, viewport, shop);

        this.viewport = viewport;
        this.tileView = new TileView(shapeRenderer, Cols, Rows);
        this.enemyView = new EnemyView(batch);
        this.towerView = new TowerView(batch);
        this.projectileView = new ProjectileView(batch);

        disposables.add(shopView); disposables.add(towerView); disposables.add(enemyView); disposables.add(projectileView);
    }

    public ShopView getShopView() {
        return shopView;
    }

    /**
     *
     * Draws the visual objects of all views
     */
    public void render(RenderData renderData) {
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);   // ← nyckelraden
        Matrix4 matrix = batch.getProjectionMatrix().cpy();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        tileView.render();
        batch.setProjectionMatrix(matrix.cpy().scale(0.2f, 0.2f, 1));

        batch.setProjectionMatrix(viewport.getCamera().combined);
        for (RenderEntity entity : renderData.getEntities()) {
            switch (entity.getType()) {
                case ENEMY:
                    enemyView.render(entity);
                    break;

                case TOWER:
                    towerView.render(entity);
                    break;

                case PROJECTILE:
                    projectileView.render(entity);
                    break;
            }
        }

        shopView.render();
    }

    /**
     * Dispose all sll textures and spritebatch
     */
    @Override
    public void dispose() {
        for (Disposeable disposeable : disposables) {
            disposeable.dispose();
        }
        batch.dispose();
    }
}
