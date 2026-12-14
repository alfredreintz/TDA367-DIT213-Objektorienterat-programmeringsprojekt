package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.monsters.BasicSlime;
import se.chalmers.grouop8.pvz.model.monsters.Enemy;
import se.chalmers.grouop8.pvz.model.monsters.FastSlime;
import se.chalmers.grouop8.pvz.model.monsters.FatSlime;

import java.util.HashMap;
import java.util.Map;

public class EnemyRenderMapper {
    private final Map<Class<? extends Enemy>, String[]> texturesMap;

    /**
     * Creates a Hashmap for all textures
     */
    public EnemyRenderMapper() {
        Map<Class<? extends Enemy>, String[]> map = new HashMap<>();

        map.put(BasicSlime.class, new String[]{"basic_slime_idle1", "basic_slime_idle2"});
        map.put(FastSlime.class, new String[]{"fast_slime_idle1", "fast_slime_idle2"});
        map.put(FatSlime.class, new String[]{"fat_slime_idle1", "fat_slime_idle2"});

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
