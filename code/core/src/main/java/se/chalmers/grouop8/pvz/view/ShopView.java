package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.Shop;

/**
 * Visual representation of the {@link se.chalmers.grouop8.pvz.model.Shop}
 * <p>
 *     No logic for the shop is found in this class
 * </p>
 */
public class ShopView {
    private ShapeRenderer shapeRenderer;
    private final SpriteBatch batch;
    private final BitmapFont resourcesFont;
    private final BitmapFont towerResourcesFont;

    private Texture shopResourcesTexture;
    private Texture shopBoxTexture;
    private Texture shopTowerTexture;
    private Sprite shopResourcesSprite;
    private Array<Sprite> shopBoxSprites;
    private Array<Sprite> shopTowersSprites;
//    private float scale;
//    private float width;
//    private float height;
    private Viewport viewport;
    private Shop shop;

    public ShopView(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont resourcesFont, BitmapFont towerResourcesFont, Viewport viewport, Shop shop) {
        this.shapeRenderer = shapeRenderer;
        this.batch = batch;
        this.viewport = viewport;
        this.shop = shop;
        this.resourcesFont = resourcesFont;
        this.towerResourcesFont = towerResourcesFont;


        // This is not dynamic atm, trying to find an abstracted way of adding textures for towers related to tower objects
        this.shopResourcesTexture = new Texture("resources_box.png");
        this.shopResourcesSprite = new Sprite(shopResourcesTexture);
        this.shopBoxTexture = new Texture("shop_box.png");
        this.shopTowerTexture= new Texture("spr_tower_crossbow.png");
        shopBoxSprites = new Array<>();
        shopTowersSprites = new Array<>();
//        shopBoxSprites.add(new Sprite(shopBoxTexture));
//        shopTowersSprites.add(new Sprite(shopTowerTexture));
        System.out.println("############################");
        System.out.println(shop.getBuyableTowers().size());
        for (int i = 0; i < shop.getBuyableTowers().size(); i++) {
            shopBoxSprites.add(new Sprite(shopBoxTexture));
        }
        shopResourcesSprite.setSize(1, 1);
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
//        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
//        shapeRenderer.setColor(Color.WHITE);
//
//        shapeRenderer.rect(
//            resourcesPosDimension[0],
//            resourcesPosDimension[1],
//            resourcesPosDimension[2],
//            resourcesPosDimension[3]
//        );
//        shapeRenderer.end();
//
        batch.begin();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        if (shop.isShopOpen()) {
            shopResourcesSprite.setX(shop.getShopColumn() - 1);
            shopResourcesSprite.setY(shop.getShopRow());
            shopResourcesSprite.draw(batch);
            resourcesFont.draw(batch, "" + shop.getResourceAmount(), shop.getShopColumn() - 0.5f, shop.getShopRow() + 0.57f);
            for (int i = 0; i < shopBoxSprites.size; i++) {
                shopBoxSprites.get(i).setX(shop.getShopColumn() + i);
                shopBoxSprites.get(i).setY(shop.getShopRow());
                shopBoxSprites.get(i).draw(batch);
                towerResourcesFont.draw(batch, "" + shop.getAvailableTowers().get(i).getCost(), shop.getShopColumn() + 0.1f + i, shop.getShopRow() + 0.2f);
            }

            for (int i = 0; i < shopTowersSprites.size; i++) {
                shopTowersSprites.get(i).setX(shop.getShopColumn() + i);
                shopTowersSprites.get(i).setY(shop.getShopRow());
                shopTowersSprites.get(i).draw(batch);
            }
        }
        batch.end();
    }


}

