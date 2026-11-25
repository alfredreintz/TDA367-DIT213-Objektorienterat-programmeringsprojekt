package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.sun.org.apache.xpath.internal.operations.Mod;
import se.chalmers.grouop8.pvz.model.ModelConfig;
import com.badlogic.gdx.math.Rectangle;
import se.chalmers.grouop8.pvz.model.Player;
import se.chalmers.grouop8.pvz.model.PlayerListener;

import javax.swing.text.View;
import java.awt.*;
import java.util.ArrayList;

/**
 * Visual representation of the {@link se.chalmers.grouop8.pvz.model.Shop}
 * <p>
 *     No logic for the shop is found in this class
 * </p>
 */
public class ShopView implements PlayerListener {
    private ShapeRenderer shapeRenderer;
    private final SpriteBatch batch;
    private final BitmapFont hudFont;

    // Commented out because we have temporarily removed the idea of a shop in the top left corner
//    private float[] shopPosDimensions = {0f, 5f, 5f, 1f};
//    private float[] shopSquaresPosDimensions = {0.1f, 5.1f, 0.8f, 0.8f};
    private float[] resourcesPosDimension = {0f, 5.5f, 1.3f, 0.5f};
    private float[] resourceTextPos = {0.2f, 5.8f};
    private int playerResources = 0;

    public ShopView(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont hudFont) {
        this.shapeRenderer = shapeRenderer;
        this.batch = batch;
        this.hudFont = hudFont;
    }


    /**
     *
     * Draws the visual objects that the shop consists of
     */
    void render() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);

        // Commented out because we have temporarily removed the idea of a shop in the top left corner
//        shapeRenderer.rect(
//            shopPosDimensions[0],
//            shopPosDimensions[1],
//            shopPosDimensions[2],
//            shopPosDimensions[3]
//        );
//        for (int i = 0; i < 5; i++) {
//            // Hard coded values, only for MVP
//            shapeRenderer.rect(i + shopSquaresPosDimensions[0],
//                shopSquaresPosDimensions[1],
//                shopSquaresPosDimensions[2],
//                shopSquaresPosDimensions[3]);
//        }
//
        shapeRenderer.rect(
            resourcesPosDimension[0],
            resourcesPosDimension[1],
            resourcesPosDimension[2],
            resourcesPosDimension[3]
        );
        shapeRenderer.end();

        batch.begin();
        hudFont.draw(batch, "Resources: " + playerResources, 100 * resourceTextPos[0], 100 * resourceTextPos[1]);
        batch.end();
    }

    @Override
    public void resourceUpdate(int resources) {
        playerResources = resources;
        System.out.println("Ny amount är " + playerResources );
    }
}
