package se.chalmers.group8.pvz;

import org.junit.jupiter.api.Test;
import se.chalmers.grouop8.pvz.model.tilemap.RenderEntity;
import se.chalmers.grouop8.pvz.model.tilemap.RenderType;

import static org.junit.jupiter.api.Assertions.*;

class RenderEntityTest {

    @Test
    void constructorStoresCorrectValues() {
        String[] renders = {"enemy.png"};
        RenderType type = RenderType.values()[0];

        RenderEntity entity = new RenderEntity(
            5.0f,
            10.0f,
            type,
            renders
        );

        assertEquals(5.0f, entity.getColumn());
        assertEquals(10.0f, entity.getRow());
        assertEquals(type, entity.getType());
        assertArrayEquals(renders, entity.getRender());
    }
}
