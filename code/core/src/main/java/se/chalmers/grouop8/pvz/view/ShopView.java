package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;

import se.chalmers.grouop8.pvz.model.GameState;
import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import se.chalmers.grouop8.pvz.model.Shop;
import se.chalmers.grouop8.pvz.model.TileMap.TowerRenderMapper;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;

/**
 * Visual representation of the {@link se.chalmers.grouop8.pvz.model.Shop}
 * <p>
 *     No logic for the shop is found in this class
 * </p>
 */
public class ShopView implements Disposeable{
    private final SpriteBatch batch;
    private final BitmapFont resourcesFont;
    private final BitmapFont towerResourcesFont;
    private final BitmapFont resourceIconFont;
    private final Viewport viewport;
    private final Shop shop;

    private final Array<Sprite> shopBoxSprites = new Array<>();;
    private final Array<Sprite> shopTowersSprites = new Array<>();;
    private final Texture shopResourcesTexture = new Texture("resources_box.png");;;
    private final Texture selectedSquareTexture = new Texture("selected_square.png");
    private final Texture resourceIconTexture = new Texture("resource_icon.png");;
    private final Texture shopBoxTexture = new Texture("shop_box.png");;
    private final Sprite shopResourcesSprite = new Sprite(shopResourcesTexture);;
    private final Sprite resourceIconSprite = new Sprite(resourceIconTexture);;
    private final Sprite selectedSquareSprite = new Sprite(selectedSquareTexture);;

    private final static int selectedSquareSpriteWidth = 1;
    private final static int selectedSquareSpriteHeight = 1;
    private final static int shopResourcesSpriteWidth = 1;
    private final static int shopResourcesSpriteHeight = 1;
    private final static float resourceIconSpriteWidth = 0.5f;
    private final static float resourceIconSpriteHeight = 0.5f;
    private final static float resourceIconSpriteX = 0.2f;
    private final static float resourceIconSpriteY = ModelConfig.HEIGHT_COLUMNS - 0.7f;
    private final static String towerTexturesLocationStartsWith = "towers/spr_";
    private final static String towerTexturesLocationEndsWith = ".png";
    private final static int shopBoxSpritesWidth = 1;
    private final static int shopBoxSpritesHeight = 1;
    private final static float shopTowersSpritesWidth = 0.5f;
    private final static float shopTowersSpritesHeight = 0.7f;
    private final static float selectedTileOffset = 1;
    private final static float resourceIconFontX = 0.8f;
    private final static float resourceIconFontY = ModelConfig.HEIGHT_COLUMNS - 0.35f;

    private final ArrayList<Texture> towerTextures = new ArrayList<>();

    public ShopView(SpriteBatch batch, BitmapFont resourcesFont, BitmapFont towerResourcesFont, BitmapFont resourceIconFont, Viewport viewport, Shop shop) {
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

        for (int i = 0; i < TowerRenderMapper.textures.size(); i++) {
            towerTextures.add(new Texture(towerTexturesLocationStartsWith + TowerRenderMapper.textures.get(i) + towerTexturesLocationEndsWith));
            shopTowersSprites.add(new Sprite(towerTextures.get(i)));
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
        
        int avaliableResources = shop.getResourceAmount();
        // A quick fix, can be done a bit more proper but this works as well
        if (GameState.getGameState() == MenuStates.GAME) {
            resourceIconSprite.draw(batch);
            resourceIconFont.draw(batch, "" + avaliableResources, resourceIconFontX, resourceIconFontY);            
        }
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

                float shopTowersSpritesX = shop.getShopColumn() + i + 0.25f;
                float shopTowersSpritesY = shop.getShopRow() + 0.1f;

                shopTowersSprites.get(i).setX(shopTowersSpritesX);
                shopTowersSprites.get(i).setY(shopTowersSpritesY);
                shopTowersSprites.get(i).draw(batch);

                int towerCost = shop.getAvailableTowers().get(i).getCost();
                if (towerCost > avaliableResources) {
                    towerResourcesFont.setColor(Color.RED);
                } else {
                    towerResourcesFont.setColor(Color.WHITE);
                }
                float towerResourcesFontX = shop.getShopColumn() + i + 0.1f;
                float towerResourcesFontY = shop.getShopRow() + 0.2f;

                towerResourcesFont.draw(batch, "" + towerCost, towerResourcesFontX, towerResourcesFontY);
            }
            float resourcesFontX = shop.getShopColumn() - 0.5f;
            float resourcesFontY = shop.getShopRow() + 0.57f;

            resourcesFont.draw(batch, "" + avaliableResources, resourcesFontX, resourcesFontY);

        }
        batch.end();
    }

    /**
     * Dispose every texture that the garbage collector can not handle
     */
    @Override
    public void dispose() {
        shopResourcesTexture.dispose();
        resourceIconTexture.dispose();
        selectedSquareTexture.dispose();
        shopBoxTexture.dispose();

        for(Texture texture : towerTextures) {
            texture.dispose();
        }
    }

}
