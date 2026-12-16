package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TowerRenderMapper;

import java.util.ArrayList;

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
    private final BitmapFont resourceIconFont;

    private Viewport viewport;
    private Shop shop;

    private Array<Sprite> shopBoxSprites = new Array<>();;
    private Array<Sprite> shopTowersSprites = new Array<>();;
    private final Texture shopResourcesTexture = new Texture("resources_box.png");;
    private final Texture shopBoxTexture = new Texture("shop_box.png");;
    private final Texture shopTowerTexture = new Texture("towers/spr_tower_crossbow.png");;
    private final Texture selectedSquareTexture = new Texture("selected_square.png");
    private final Texture resourceIconTexture = new Texture("resource_icon.png");;
    private final Sprite shopResourcesSprite = new Sprite(shopResourcesTexture);;
    private final Sprite resourceIconSprite = new Sprite(resourceIconTexture);;
    private final Sprite selectedSquareSprite = new Sprite(selectedSquareTexture);;

    // Many of these fields can be local variables inside either the constructor or in the render() method
    // ... but keeping them as global private variables increases readability inside the methods
    // ... makes it easier to reuse the variables in a new method (OCP)
    private final int selectedSquareSpriteWidth = 1;
    private final int selectedSquareSpriteHeight = 1;
    private final int shopResourcesSpriteWidth = 1;
    private final int shopResourcesSpriteHeight = 1;
    private final float resourceIconSpriteWidth = 0.5f;
    private final float resourceIconSpriteHeight = 0.5f;
    private final float resourceIconSpriteX = 0.2f;
    private final float resourceIconSpriteY = ModelConfig.HEIGHT_COLUMNS - 0.7f;
    private final String towerTexturesLocationStartsWith = "towers/spr_";
    private final String towerTexturesLocationEndsWith = ".png";
    private final int shopBoxSpritesWidth = 1;
    private final int shopBoxSpritesHeight = 1;
    private final float shopTowersSpritesWidth = 0.5f;
    private final float shopTowersSpritesHeight = 0.7f;
    private final float selectedTileOffset = 1;
    private final float resourceIconFontX = 0.8f;
    private final float resourceIconFontY = ModelConfig.HEIGHT_COLUMNS - 0.35f;
    private float towerResourcesFontX;
    private float towerResourcesFontY;
    private float resourcesFontX;
    private float resourcesFontY;
    private float shopTowersSpritesX;
    private float shopTowersSpritesY;

    public ShopView(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont resourcesFont, BitmapFont towerResourcesFont, BitmapFont resourceIconFont, Viewport viewport, Shop shop) {
        this.shapeRenderer = shapeRenderer;
        this.batch = batch;
        this.viewport = viewport;
        this.shop = shop;
        this.resourcesFont = resourcesFont;
        this.resourceIconFont = resourceIconFont;
        this.towerResourcesFont = towerResourcesFont;


        selectedSquareSprite.setSize(selectedSquareSpriteWidth, selectedSquareSpriteHeight);
        shopResourcesSprite.setSize(shopResourcesSpriteWidth, shopResourcesSpriteHeight);
        resourceIconSprite.setSize(resourceIconSpriteWidth, resourceIconSpriteHeight);
        resourceIconSprite.setX(resourceIconSpriteX);
        resourceIconSprite.setY(resourceIconSpriteY);

        for (String texture : TowerRenderMapper.textures) {
            shopTowersSprites.add(new Sprite(new Texture(towerTexturesLocationStartsWith + texture + towerTexturesLocationEndsWith)));
        }
        for (int i = 0; i < shopTowersSprites.size; i++) {
            shopBoxSprites.add(new Sprite(shopBoxTexture));
        }
        for (Sprite sprite : shopBoxSprites) {
            sprite.setSize(shopBoxSpritesWidth, shopBoxSpritesHeight);
        }
        for (Sprite sprite : shopTowersSprites) {
            sprite.setSize(shopTowersSpritesWidth, shopTowersSpritesHeight);
        }
    }


    /**
     *
     * Draws the visual objects that the shop consists of
     */
    void render() {
        batch.begin();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        resourceIconSprite.draw(batch);

        int avaliableResources = shop.getResourceAmount();
        resourceIconFont.draw(batch, "" + avaliableResources, resourceIconFontX, resourceIconFontY);
        if (shop.isShopOpen()) {

            selectedSquareSprite.setX(shop.getShopColumn() - selectedTileOffset);
            selectedSquareSprite.setY(shop.getShopRow() - selectedTileOffset);
            selectedSquareSprite.draw(batch);

            shopResourcesSprite.setX(shop.getShopColumn() - selectedTileOffset);
            shopResourcesSprite.setY(shop.getShopRow());
            shopResourcesSprite.draw(batch);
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
                towerResourcesFontX = shop.getShopColumn() + 0.1f;
                towerResourcesFontY = shop.getShopRow() + 0.2f;

                towerResourcesFont.draw(batch, "" + towerCost, towerResourcesFontX, towerResourcesFontY);

                shopTowersSpritesX = shop.getShopColumn() + i + 0.25f;
                shopTowersSpritesY = shop.getShopColumn() + i + 0.25f;

                shopTowersSprites.get(i).setX(shop.getShopColumn() + i + 0.25f);
                shopTowersSprites.get(i).setY(shop.getShopRow() +0.1f);
                shopTowersSprites.get(i).draw(batch);
            }
            resourcesFontX = shop.getShopColumn() - 0.5f;
            resourcesFontY = shop.getShopRow() + 0.57f;

            resourcesFont.draw(batch, "" + avaliableResources, resourceIconFontX, resourcesFontY);

        }
        batch.end();
    }


}

