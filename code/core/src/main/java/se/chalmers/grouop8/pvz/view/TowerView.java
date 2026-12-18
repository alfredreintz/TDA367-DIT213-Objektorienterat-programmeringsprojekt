package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// Ths is a temporary view, only for visualization and
// ... we probably need to abstract this a lot more later on
public class TowerView implements Disposeable{
    private SpriteBatch batch;

    private float maxWidth = 0.9f;
    private float maxHeight = 0.9f;
    private final float entityColumnOffsetX = 0.25f;
    private final float entityColumnOffsetY = 0.05f;

    private float scale;
    private float width;
    private float height;

    private final Map<String, Texture> towerTextures = new HashMap<>();

    public TowerView(SpriteBatch batch){
        this.batch = batch;
    }

    public void setScale(Texture texture) {
        scale = Math.min(maxWidth / texture.getWidth(), maxHeight / texture.getHeight()) ;
        width = texture.getWidth() * scale;
        height = texture.getHeight() * scale;
    }

    /**
     * Gets an existing texture or creates it if it doesn't exist.
     */
    public Texture getTexture(RenderEntity entity) {
        String path = "towers/spr_" + entity.getRender()[0] + ".png";

        return towerTextures.computeIfAbsent(path, Texture::new);
    }

    /**
     * Renders the tower from the entity containing the information from the model of where it should be drawn
     * @param entity the RenderEntity
     */
    public void render(RenderEntity entity) {
        batch.begin();

        Texture texture = getTexture(entity);
        setScale(texture);

        batch.draw(
            texture,
            entity.getColumn() + entityColumnOffsetX,
            entity.getRow() + entityColumnOffsetY,
            width,
            height);

        batch.end();
        texture.dispose();
    }

    /**
     * Disposes all cached textures.
     */
    @Override
    public void dispose() {
        for (Texture texture : towerTextures.values()) {
            texture.dispose();
        }

        towerTextures.clear();
    }
}
