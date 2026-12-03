package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import se.chalmers.grouop8.pvz.controller.RenderEntity;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;

// Enemy rendering, works by reading of an enemy storage in EnemyFactory and rendering all enemies inside it
public class EnemyView {
    SpriteBatch batch;
    Texture idle1;
    Texture idle2;
    Texture[] frames;

    private float maxWidth = 0.7f;
    private float maxHeight = 0.7f;
    private float scale;
    private float width;
    private float height;

    private final float animationCD = 0.75f;
    private float animationTimer;
    private int currentFrame = 0;

    public EnemyView(SpriteBatch batch){
        this.batch = batch;
        idle1 = new Texture("slime_idle1.png");
        idle2 = new Texture("slime_idle2.png");

        scale = Math.min(maxWidth / idle1.getWidth(), maxHeight / idle1.getHeight());
        width = idle1.getWidth() * scale;
        height = idle1.getHeight() * scale;

        frames = new Texture[] {idle1, idle2};
    }

    public void render(RenderEntity entity) {
        float delta = Gdx.graphics.getDeltaTime();
        animationTimer += delta;
        if (animationTimer >= animationCD) {
            animationTimer -= animationCD;
            currentFrame = (currentFrame + 1) % frames.length;
        }

        batch.begin();

        batch.draw(frames[currentFrame], entity.getColumn() , entity.getRow() + 0.15f, width, height);

        batch.end();;
    }
}
