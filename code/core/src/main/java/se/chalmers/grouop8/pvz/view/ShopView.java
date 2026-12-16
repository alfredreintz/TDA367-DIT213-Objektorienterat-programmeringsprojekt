package se.chalmers.grouop8.pvz.view;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;

import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TowerRenderMapper;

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
    private Texture selectedSquareTexture;
    private Sprite selectedSquareSprite;

    public ShopView(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont resourcesFont, BitmapFont towerResourcesFont, Viewport viewport, Shop shop) {
        this.shapeRenderer = shapeRenderer;
        this.batch = batch;
        this.viewport = viewport;
        this.shop = shop;
        this.resourcesFont = resourcesFont;
        this.towerResourcesFont = towerResourcesFont;


        // This is not dynamic atm, trying to find an abstracted way of adding textures for towers related to tower objects
        this.selectedSquareTexture = new Texture("selected_square.png");
        this.selectedSquareSprite = new Sprite(selectedSquareTexture);
        selectedSquareSprite.setSize(1, 1);
        this.shopResourcesTexture = new Texture("resources_box.png");
        this.shopResourcesSprite = new Sprite(shopResourcesTexture);
        this.shopBoxTexture = new Texture("shop_box.png");
        this.shopTowerTexture= new Texture("towers/spr_tower_crossbow.png");
        shopBoxSprites = new Array<>();
        shopTowersSprites = new Array<>();
        for (String texture : TowerRenderMapper.textures) {
            shopTowersSprites.add(new Sprite(new Texture("towers/spr_" + texture + ".png")));
        }
        for (int i = 0; i < shopTowersSprites.size; i++) {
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
    void render(ArrayList textures) {
        batch.begin();
        batch.setProjectionMatrix(viewport.getCamera().combined);
//
        if (shop.isShopOpen()) {

            selectedSquareSprite.setX(shop.getShopColumn() - 1);
            selectedSquareSprite.setY(shop.getShopRow() - 1);
            selectedSquareSprite.draw(batch);

            shopResourcesSprite.setX(shop.getShopColumn() - 1);
            shopResourcesSprite.setY(shop.getShopRow());
            shopResourcesSprite.draw(batch);
            int avaliableResources = shop.getResourceAmount();
            resourcesFont.draw(batch, "" + avaliableResources, shop.getShopColumn() - 0.5f, shop.getShopRow() + 0.57f);
            for (int i = 0; i < shopTowersSprites.size; i++) {
                shopBoxSprites.get(i).setX(shop.getShopColumn() + i);
                shopBoxSprites.get(i).setY(shop.getShopRow());
                shopBoxSprites.get(i).draw(batch);

                int towerCost = shop.getAvailableTowers().get(i).getCost();
                if (towerCost > avaliableResources) {
                    towerResourcesFont.setColor(Color.RED);
                } else {
                    towerResourcesFont.setColor(Color.WHITE);
                }
                towerResourcesFont.draw(batch, "" + towerCost, shop.getShopColumn() + 0.1f + i, shop.getShopRow() + 0.2f);


                shopTowersSprites.get(i).setX(shop.getShopColumn() + i + 0.25f);
                shopTowersSprites.get(i).setY(shop.getShopRow() +0.1f);
                shopTowersSprites.get(i).draw(batch);
            }

        }
        batch.end();
    }


}

