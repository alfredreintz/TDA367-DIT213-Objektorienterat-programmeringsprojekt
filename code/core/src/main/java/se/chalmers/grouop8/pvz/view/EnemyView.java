package se.chalmers.grouop8.pvz.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.monsters.EnemyFactory;

// Enemy rendering, works by reading of an enemy storage in EnemyFactory and rendering all enemies inside it
public class EnemyView {
    ShapeRenderer shapeRenderer;

    public EnemyView(ShapeRenderer shapeRenderer){
        this.shapeRenderer = shapeRenderer;
    }

    public void render() {
        shapeRenderer.setAutoShapeType(true);
        shapeRenderer.begin();
        for (Enemy enemy : EnemyFactory.getEnemyStorage()) {
            shapeRenderer.setColor(Color.BLUE);
            shapeRenderer.rect((float)(enemy.getX()), (float)(enemy.getY() + 0.25f), 0.4f, 0.5f); // TODO: discuss appropriate getY() + offset value for centering
        }
        shapeRenderer.end();
    }
}
