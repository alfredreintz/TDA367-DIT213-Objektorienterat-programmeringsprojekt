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
        for (Enemy enemy : EnemyFactory.getSpawnedEnemies()) {
            shapeRenderer.setColor(Color.ORANGE);
            shapeRenderer.rect((float)(enemy.getX()), (float)(enemy.getY()), enemy.getWidth(), enemy.getHeight()); // TODO: discuss appropriate getY() + offset value for centering
            
        }
        shapeRenderer.end();
    }
}
