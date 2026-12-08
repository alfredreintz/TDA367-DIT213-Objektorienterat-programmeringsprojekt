package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.ShopListener;

/**
 * Visual representation of the {@link se.chalmers.grouop8.pvz.model.Shop}
 * <p>
 *     No logic for the shop is found in this class
 * </p>
 */
public class ShopView implements ShopListener {
    private ShapeRenderer shapeRenderer;
    private final SpriteBatch batch;
    private final BitmapFont hudFont;

    // Commented out because we have temporarily removed the idea of a shop in the top left corner
//    private float[] shopPosDimensions = {0f, 5f, 5f, 1f};
//    private float[] shopSquaresPosDimensions = {0.1f, 5.1f, 0.8f, 0.8f};
    private float[] resourcesPosDimension = {0f, 5.5f, 1.8f, 0.5f};
    private float[] resourceTextPos = {0.2f, 29.2f};
    private int playerResources = 100;

    private Texture shopBox;
    private Sprite shopSprite;
//    private float scale;
//    private float width;
//    private float height;
    private Viewport viewport;

    public ShopView(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont hudFont, Viewport viewport) {
        this.shapeRenderer = shapeRenderer;
        this.batch = batch;
        this.hudFont = hudFont;
        this.viewport = viewport;

        this.shopBox = new Texture("shop_box.png");
        shopSprite = new Sprite(shopBox);
        shopSprite.setSize(1.0f, 1.0f);
    }


    /**
     *
     * Draws the visual objects that the shop consists of
     */
    void render() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);

        shapeRenderer.rect(
            resourcesPosDimension[0],
            resourcesPosDimension[1],
            resourcesPosDimension[2],
            resourcesPosDimension[3]
        );
        shapeRenderer.end();

        batch.begin();

        hudFont.draw(batch, "Resources: " + playerResources,  resourceTextPos[0], resourceTextPos[1]);

        batch.setProjectionMatrix(viewport.getCamera().combined);
        shopSprite.setX(1);
        shopSprite.setY(1);
        shopSprite.draw(batch);
        batch.end();
    }


    @Override
    public void toggleShop(int column, int row, boolean open) {
        //TODO - IMPLEMENT THIS
    }

    @Override
    public void updateResources(int resourceAmount) {
        /**
         * OBS ENLIGT ROBIN ADAMS SÅ ÄR DETTA EN CODE SMELL, OM MÖJLIGT KOLLA OM DET FINNS ETT SÄTT
         * ATT INTE BEHÖVA SPARA RESOURCES LOKALT (kallas data-duplication)
         */
        playerResources = resourceAmount;
    }
}

