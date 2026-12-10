package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

public class ProjectileView {
    SpriteBatch batch;
    Texture arrow;

    private float maxWidth = 0.2f;
    private float maxHeight = 0.2f;
    private float scale;
    private float width;
    private float height;

    public ProjectileView(SpriteBatch batch){
        this.batch = batch;
        arrow = new Texture("projectiles/spr_tower_crossbow_projectile.png");

        scale = Math.min(maxWidth / arrow.getWidth(), maxHeight / arrow.getHeight());
        width = arrow.getWidth() * scale;
        height = arrow.getHeight() * scale;
    }

    /**
     * Renders the projectile from the entity containing the information from the model of where it should be drawn
     * @param entity the RenderEntity
     */
    public void render(RenderEntity entity) {
        batch.begin();

        batch.draw(
            new Texture("projectiles/spr_" + entity.getRender()[0] + ".png"),
            entity.getColumn() + 0.35f,
            entity.getRow() + 0.6f,
            width / 2f,
            height / 2f,
            width, height,
            1f, 1f,
            270f,
            0, 0,
            arrow.getWidth(), arrow.getHeight(),
            false, false);

        batch.end();
    }
}

