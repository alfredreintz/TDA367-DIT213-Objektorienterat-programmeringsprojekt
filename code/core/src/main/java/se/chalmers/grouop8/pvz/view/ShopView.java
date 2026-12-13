package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TileMap;
import se.chalmers.grouop8.pvz.model.plants.TowerType;

/**
 * Visual representation of the {@link se.chalmers.grouop8.pvz.model.Shop}
 * <p>
 *     No logic for the shop is found in this class
 * </p>
 */
public class ShopView {
    private ShapeRenderer shapeRenderer;
    private final SpriteBatch batch;
    private final BitmapFont hudFont;

    // Commented out because we have temporarily removed the idea of a shop in the top left corner
//    private float[] shopPosDimensions = {0f, 5f, 5f, 1f};
//    private float[] shopSquaresPosDimensions = {0.1f, 5.1f, 0.8f, 0.8f};
    private float[] resourcesPosDimension = {0f, 5.5f, 1.8f, 0.5f};
    private float[] resourceTextPos = {0.2f, 29.2f};
    private int playerResources;

    private Texture shopBoxTexture;
    private Texture shopTowerTexture;
    private Array<Sprite> shopBoxSprites;
    private Array<Sprite> shopTowersSprites;
//    private float scale;
//    private float width;
//    private float height;
    private Viewport viewport;
    private Shop shop;

    public ShopView(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont hudFont, Viewport viewport, Shop shop) {
        this.shapeRenderer = shapeRenderer;
        this.batch = batch;
        this.hudFont = hudFont;
        this.viewport = viewport;
        this.shop = shop;
        this.playerResources = shop.getResourceAmount();


        // This is not dynamic atm, trying to find an abstracted way of adding textures for towers related to tower objects
        this.shopBoxTexture = new Texture("shop_box.png");
        this.shopTowerTexture= new Texture("towers/spr_tower_crossbow.png");
        shopBoxSprites = new Array<>();
        shopTowersSprites = new Array<>();
        shopBoxSprites.add(new Sprite(shopBoxTexture));
        shopTowersSprites.add(new Sprite(shopTowerTexture));
        for (Sprite sprite : shopBoxSprites) {
            sprite.setSize(1, 1);
        }
        for (Sprite sprite : shopTowersSprites) {
            sprite.setSize(0.5f, 0.7f);
        }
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

        hudFont.draw(batch, "Resources: " + shop.getResourceAmount(),  resourceTextPos[0], resourceTextPos[1]);

        batch.setProjectionMatrix(viewport.getCamera().combined);
        if (shop.isShopOpen()) {
            for (int i = 0; i < shopTowersSprites.size; i++) {
                shopBoxSprites.get(i).setX(shop.getShopColumn());
                shopBoxSprites.get(i).setY(shop.getShopRow());
                shopBoxSprites.get(i).draw(batch);
            }
            for (int i = 0; i < shopTowersSprites.size; i++) {
                shopTowersSprites.get(i).setX(shop.getShopColumn());
                shopTowersSprites.get(i).setY(shop.getShopRow());
                shopTowersSprites.get(i).draw(batch);
            }
        }
        batch.end();
    }


}

