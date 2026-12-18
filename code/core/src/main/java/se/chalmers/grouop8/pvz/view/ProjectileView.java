package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

import java.awt.image.AreaAveragingScaleFilter;
import java.sql.Array;
import java.util.ArrayList;

public class ProjectileView implements Disposeable{
    private final SpriteBatch batch;

    private final float maxWidth = 0.2f;
    private final float maxHeight = 0.2f;
    private final ArrayList<Texture> projectileTextures = new ArrayList<>();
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
     * Creates a specific texture for the entity and makes it possible to dispose it later
     * @param entity the RenderEntity
     * @return texture created from asset
     */
    public Texture getTexture(RenderEntity entity) {
        String projectileTexturesLocationStartsWith = "projectiles/spr_";
        String projectileTexturesLocationEndsWith = ".png";
        Texture texture = new Texture(projectileTexturesLocationStartsWith + entity.getRender()[0] + projectileTexturesLocationEndsWith);
        projectileTextures.add(texture);
        return texture;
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
     * Dispose all sll textures
     */
    @Override
    public void dispose() {
        for (Texture texture : projectileTextures) {
            texture.dispose();
        }
    }
}

