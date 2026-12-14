package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.monsters.BasicSlime;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;

import java.util.HashMap;
import java.util.Map;

public class EnemyRenderMapper {
    private final Map<Class<? extends Enemy>, String[]> texturesMap;

    /**
     * Creates a Hashmap for all textures
     */
    public EnemyRenderMapper() {
        Map<Class<? extends Enemy>, String[]> map = new HashMap<>();

        map.put(BasicSlime.class, new String[]{"slime_idle1", "slime_idle2"});

        this.texturesMap = map;
    }

    /**
     * Creates a RenderEntity to parse over to the View
     * @param enemy input Enemy
     * @return RenderEntity
     */
    public RenderEntity createEntity(Enemy enemy) {
        String[] keys = texturesMap.get(enemy.getClass());

        if (keys[0] == null) {
            throw new IllegalArgumentException("This texture doesn't exist yet");
        }

        return new RenderEntity(enemy.getX(), enemy.getY(), RenderType.MONSTER, keys);
    }
}
