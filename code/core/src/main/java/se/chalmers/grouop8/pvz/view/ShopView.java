package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.sun.org.apache.xpath.internal.operations.Mod;
import se.chalmers.grouop8.pvz.model.ModelConfig;

import javax.swing.text.View;
import java.awt.*;
import java.util.ArrayList;

public class ShopView {
    private ShapeRenderer shapeRenderer;
    private final SpriteBatch batch;
    private final BitmapFont hudFont;

    private float[] shopPosDimensions = {0f, 5f, 5f, 1f};
    private float[] resourcesPosDimension = {0, 4.5f, 2f, 0.5f};

    public ShopView(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont hudFont) {
        this.shapeRenderer = shapeRenderer;
        this.batch = batch;
        this.hudFont = hudFont;
    }

    void render() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(
            shopPosDimensions[0],
            shopPosDimensions[1],
            shopPosDimensions[2],
            shopPosDimensions[3]
        );
        shapeRenderer.rect(
            resourcesPosDimension[0],
            resourcesPosDimension[1],
            resourcesPosDimension[2],
            resourcesPosDimension[3]
        );
        shapeRenderer.end();

        batch.begin();
        // TODO: Implement a class for fonts
        hudFont.draw(batch, "Resources: ", 1, 1);
        batch.end();
    }

}
