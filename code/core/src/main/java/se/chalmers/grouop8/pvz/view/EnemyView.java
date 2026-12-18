package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// Enemy rendering, works by reading of an enemy storage in EnemyFactory and rendering all enemies inside it
public class EnemyView implements Disposeable {
    private final SpriteBatch batch;

    private float maxWidth = 0.7f;
    private float maxHeight = 0.7f;
    private float scale;
    private float width;
    private float height;

    private final float animationCD = 0.75f;
    private float animationTimer;
    private int currentFrame = 0;

    private static float spriteHeightOffset = 0.15f;
    private final Map<String, Texture> enemyTextures = new HashMap<>();

    public EnemyView(SpriteBatch batch){
        this.batch = batch;
    }

    /**
     * Gets an existing texture or creates it if it doesn't exist.
     */
    public Texture getTexture(RenderEntity entity, int frame) {
        String path = "enemies/" + entity.getRender()[frame] + ".png";

        return enemyTextures.computeIfAbsent(path, Texture::new);
    }

    public void setScale(Texture texture) {
        scale = Math.min(maxWidth / texture.getWidth(), maxHeight / texture.getHeight()) ;
        width = texture.getWidth() * scale;
        height = texture.getHeight() * scale;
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

        Texture texture = getTexture(entity, currentFrame);

        batch.begin();

        setScale(texture);

        batch.draw(
            texture,
            entity.getColumn(),
            entity.getRow() + spriteHeightOffset,
            width,
            height
        );

        batch.end();
    }

     /**
     * Disposes all cached textures.
     */
    @Override
    public void dispose() {
        for (Texture texture : enemyTextures.values()) {
            texture.dispose();
        }

        enemyTextures.clear();
    }
}
