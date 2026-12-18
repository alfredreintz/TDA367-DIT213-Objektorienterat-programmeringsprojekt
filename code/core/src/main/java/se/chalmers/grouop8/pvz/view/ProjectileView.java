package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

import java.awt.image.AreaAveragingScaleFilter;
import java.sql.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ProjectileView implements Disposeable{
    private final SpriteBatch batch;

    private final float maxWidth = 0.2f;
    private final float maxHeight = 0.2f;
    private final Map<String, Texture> projectileTextures = new HashMap<>();
    private float scale;
    private float width;
    private float height;

    private static float xOffset = 0.35f;
    private static float yOffset = 0.6f;
    private static float rotation = 270f;

    public ProjectileView(SpriteBatch batch){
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
        String path = "projectiles/spr_" + entity.getRender()[0] + ".png";

        return projectileTextures.computeIfAbsent(path, Texture::new);
    }

    /**
     * Renders the projectile from the entity containing the information from the model of where it should be drawn
     * @param entity the RenderEntity
     */
    public void render(RenderEntity entity) {
        batch.begin();

        Texture texture = getTexture(entity);
        setScale(texture);
        batch.draw(
            texture,
            entity.getColumn() + xOffset,
            entity.getRow() + yOffset,
            width / 2f,
            height / 2f,
            width, height,
            1f, 1f,
            rotation,
            0, 0,
            texture.getWidth(), texture.getHeight(),
            false, false);

        batch.end();
        texture.dispose();
    }

    /**
     * Disposes all cached textures.
     */
    @Override
    public void dispose() {
        for (Texture texture : projectileTextures.values()) {
            texture.dispose();
        }

        projectileTextures.clear();
    }
}

