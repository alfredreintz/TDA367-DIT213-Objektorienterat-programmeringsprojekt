package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import se.chalmers.grouop8.pvz.model.TileMap.RenderEntity;

// Ths is a temporary view, only for visualization and
// ... we probably need to abstract this a lot more later on
public class TowerView {
    private SpriteBatch batch;

    private float maxWidth = 0.9f;
    private float maxHeight = 0.9f;
    private final float entityColumnOffsetX = 0.25f;
    private final float entityColumnOffsetY = 0.05f;
    private final String towerTexturesLocationStartsWith = "towers/spr_";
    private final String towerTexturesLocationEndsWith = ".png";

    private float scale;
    private float width;
    private float height;


    public TowerView(SpriteBatch batch){
        this.batch = batch;
    }

    public void setScale(Texture texture) {
        scale = Math.min(maxWidth / texture.getWidth(), maxHeight / texture.getHeight()) ;
        width = texture.getWidth() * scale;
        height = texture.getHeight() * scale;
    }

    /**
     * Renders the tower from the entity containing the information from the model of where it should be drawn
     * @param entity the RenderEntity
     */
    public void render(RenderEntity entity) {
        batch.begin();

        Texture texture = new Texture(towerTexturesLocationStartsWith + entity.getRender()[0] + towerTexturesLocationEndsWith);
        setScale(texture);
        batch.draw(
            texture,
            entity.getColumn() + entityColumnOffsetX,
            entity.getRow() + entityColumnOffsetY,
            width,
            height);

        batch.end();
    }
}
