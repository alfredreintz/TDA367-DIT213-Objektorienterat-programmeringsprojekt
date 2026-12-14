package se.chalmers.grouop8.pvz.model.TileMap;

import se.chalmers.grouop8.pvz.model.plants.Arrow;
import se.chalmers.grouop8.pvz.model.plants.Cannonball;
import se.chalmers.grouop8.pvz.model.plants.Projectile;

import java.util.HashMap;
import java.util.Map;

public class ProjectileRenderMapper {
    private final Map<Class<? extends Projectile>, String[]> texturesMap;

    /**
     * Creates a Hashmap for all textures
     */
    public ProjectileRenderMapper() {
        Map<Class<? extends Projectile>, String[]> map = new HashMap<>();

        map.put(Arrow.class, new String[] {"tower_crossbow_projectile"});
        map.put(Cannonball.class, new String[]{"tower_cannon_projectile"});

        this.texturesMap = map;
    }

    /**
     * Creates a RenderEntity to parse over to the View
     * @param proj input Projectile
     * @return RenderEntity
     */
    public RenderEntity createEntity(Projectile proj) {
        String[] keys = texturesMap.get(proj.getClass());

        if (keys[0] == null) {
            throw new IllegalArgumentException("This texture doesn't exist yet");
        }

        return new RenderEntity(proj.getColumn(), proj.getRow(), RenderType.PROJECTILE, keys);
    }
}
