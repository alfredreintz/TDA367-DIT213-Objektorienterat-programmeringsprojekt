package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.controller.RenderEntity;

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
        arrow = new Texture("spr_tower_crossbow_projectile.png");

        scale = Math.min(maxWidth / arrow.getWidth(), maxHeight / arrow.getHeight());
        width = arrow.getWidth() * scale;
        height = arrow.getHeight() * scale;
    }

    public void render(RenderEntity entity) {
        batch.begin();

        batch.draw(arrow,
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

