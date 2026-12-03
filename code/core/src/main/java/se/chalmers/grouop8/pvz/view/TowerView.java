package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.controller.RenderEntity;
import se.chalmers.grouop8.pvz.model.plants.Tower;

import java.awt.*;

// Ths is a temporary view, only for visualization and
// ... we probably need to abstract this a lot more later on
public class TowerView {
    private SpriteBatch batch;
    private Texture towerTexture;

    private float maxWidth = 0.9f;
    private float maxHeight = 0.9f;
    private float scale;
    private float width;
    private float height;

    public TowerView(SpriteBatch batch){
        this.batch = batch;
        towerTexture = new Texture("spr_tower_crossbow.png");

        scale = Math.min(maxWidth / towerTexture.getWidth(), maxHeight / towerTexture.getHeight());
        width = towerTexture.getWidth() * scale;
        height = towerTexture.getHeight() * scale;
    }

    public void render(RenderEntity entity) {
        batch.begin();

        batch.draw(towerTexture, entity.getColumn() + 0.25f, entity.getRow() + 0.05f, width, height);

        batch.end();
    }
}
