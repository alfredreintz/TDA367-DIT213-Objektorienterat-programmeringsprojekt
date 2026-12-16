package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.viewport.Viewport;

import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.RenderData;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;
import se.chalmers.grouop8.pvz.model.TileMap.TowerRenderMapper;


/**
 * Main view class of the game
 * <p>
 *     Used to initialize all views in the game, and delegate view methods
 * </p>
 */
public class GameView {
    private Viewport viewport;
    private Shop shop;
    private TileView tileView;
    private EnemyView enemyView;
    private TowerView towerView;
    private ProjectileView projectileView;

    private final SpriteBatch batch = new SpriteBatch();
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();

    private FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto-Regular.ttf"));
    private FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
    private BitmapFont resourcesFont;
    private BitmapFont towerResourcesxFont;
    private BitmapFont resourceIconFont;


    private final ShopView shopView;

    public GameView(Viewport viewport, int Cols, int Rows, Shop shop) {
        parameter.size = 20;
        resourcesFont = generator.generateFont(parameter);
        resourcesFont.setUseIntegerPositions(false);
        // hudFont = new BitmapFont();
        resourcesFont.getData().setScale(1f / 100f);
        parameter.size = 15;
        towerResourcesxFont = generator.generateFont(parameter);
        towerResourcesxFont.setUseIntegerPositions(false);
        towerResourcesxFont.getData().setScale(1f / 100f);

        parameter.size = 30;
        resourceIconFont = generator.generateFont(parameter);
        resourceIconFont.setUseIntegerPositions(false);
        resourceIconFont.getData().setScale(1f / 100f);

        generator.dispose();

        shopView = new ShopView(shapeRenderer, batch, resourcesFont, towerResourcesxFont, resourceIconFont, viewport, shop);

        this.viewport = viewport;
        this.shop = shop;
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
}
