package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

// Ths is a temporary view, only for visualization and
// ... we probably need to abstract this a lot more later on
public class TowerView {
    private SpriteBatch batch;
    private Texture crossbowTexture;
    private Texture cannonTexture;
    private Texture iceTexture;
    private Texture poisonTexture;
    private Texture lightningTexture;
    private Texture wallTexture;

    private float maxWidth = 0.9f;
    private float maxHeight = 0.9f;
    private float scale;
    private float width;
    private float height;

    public TowerView(SpriteBatch batch){
        this.batch = batch;
        crossbowTexture = new Texture("towers/spr_tower_crossbow.png");

        scale = Math.min(maxWidth / crossbowTexture.getWidth(), maxHeight / crossbowTexture.getHeight());
        width = crossbowTexture.getWidth() * scale;
        height = crossbowTexture.getHeight() * scale;
    }

    public void render(RenderEntity entity) {
        batch.begin();

        batch.draw(
            new Texture("towers/spr_" + entity.getRender()[0] + ".png"),
            entity.getColumn() + 0.25f,
            entity.getRow() + 0.05f,
            width,
            height);

        batch.end();
    }
}
