package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.tilemap.RenderData;
import se.chalmers.grouop8.pvz.model.tilemap.RenderEntity;
import se.chalmers.grouop8.pvz.model.tilemap.RenderType;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class RenderDataTest {

    @Test
    void constructorStoresEntities() {
        ArrayList<RenderEntity> entities = new ArrayList<>();

        RenderEntity entity = new RenderEntity(
            1.0f,
            2.0f,
            RenderType.values()[0],
            new String[]{"texture.png"}
        );

        entities.add(entity);

        RenderData renderData = new RenderData(entities);

        assertEquals(1, renderData.getEntities().size());
        assertSame(entity, renderData.getEntities().get(0));
    }

    @Test
    void emptyListReturnsEmptyEntities() {
        RenderData renderData = new RenderData(new ArrayList<>());

        assertTrue(renderData.getEntities().isEmpty());
    }
}
