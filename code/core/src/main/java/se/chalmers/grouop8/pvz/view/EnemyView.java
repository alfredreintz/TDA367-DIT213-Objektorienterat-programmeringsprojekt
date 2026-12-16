package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

// Enemy rendering, works by reading of an enemy storage in EnemyFactory and rendering all enemies inside it
public class EnemyView {
    private final SpriteBatch batch;
    private final Texture idle1;

    private float maxWidth = 0.7f;
    private float maxHeight = 0.7f;
    private float scale;
    private float width;
    private float height;

    private final float animationCD = 0.75f;
    private float animationTimer;
    private int currentFrame = 0;

    private static float spriteHeightOffset = 0.15f;

    public EnemyView(SpriteBatch batch){
        this.batch = batch;
        idle1 = new Texture("enemies/basic_slime_idle1.png");

        scale = Math.min(maxWidth / idle1.getWidth(), maxHeight / idle1.getHeight());
        width = idle1.getWidth() * scale;
        height = idle1.getHeight() * scale;
    }

    /**
     * Renders the enemy from the entity containing the information from the model of where it should be drawn
     * It also changes the Texture every set cooldown to create an animation.
     * @param entity the RenderEntity
     */
    public void render(RenderEntity entity) {
        float delta = Gdx.graphics.getDeltaTime();
        animationTimer += delta;
        if (animationTimer >= animationCD) {
            animationTimer -= animationCD;
            currentFrame = (currentFrame + 1) % entity.getRender().length;
        }

        batch.begin();

        batch.draw(
            new Texture("enemies/" + entity.getRender()[currentFrame] + ".png"),
            entity.getColumn(),
            entity.getRow() + spriteHeightOffset,
            width,
            height);

        batch.end();
    }
}
