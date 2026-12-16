package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

public class ProjectileView {
    private final SpriteBatch batch;

    private final static float ENEMY_WIDTH = 0.35f;
    private final float maxWidth = 0.2f;
    private final float maxHeight = 0.2f;
    private float scale;
    private float width;
    private float height;

    public ProjectileView(SpriteBatch batch){
        this.batch = batch;
    }

    public void setScale(Texture texture) {
        scale = Math.min(maxWidth / texture.getWidth(), maxHeight / texture.getHeight()) ;
        width = texture.getWidth() * scale;
        height = texture.getHeight() * scale;
    }

    /**
     * Renders the projectile from the entity containing the information from the model of where it should be drawn
     * @param entity the RenderEntity
     */
    public void render(RenderEntity entity) {
        batch.begin();

        Texture texture = new Texture("projectiles/spr_" + entity.getRender()[0] + ".png");
        setScale(texture);
        batch.draw(
            texture,
            entity.getColumn() + 0.35f,
            entity.getRow() + 0.6f,
            width / 2f,
            height / 2f,
            width, height,
            1f, 1f,
            270f,
            0, 0,
            texture.getWidth(), texture.getHeight(),
            false, false);

        batch.end();
    }
}

