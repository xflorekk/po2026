package agh.po.symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EngineTest {

    @Test
    void testEngineOnAndOff() {
        Engine engine = new Engine("Fiat", "650E", 1500, 65, 500, 4500);
        assertEquals(0, engine.getRevolutions());

        engine.engineOn();
        assertEquals(1000, engine.getRevolutions());

        engine.engineOff();
        assertEquals(0, engine.getRevolutions());
    }

    @Test
    void testRevolutionsStepUpAndDown() {
        Engine engine = new Engine("VW", "2.0 TDI", 8500, 155, 500, 2000);
        engine.engineOn();

        engine.revolutionsStepUp();
        assertEquals(1500, engine.getRevolutions());

        // Nie powinno przekroczyć revolutionsMax (2000)
        engine.revolutionsStepUp();
        engine.revolutionsStepUp();
        assertEquals(2000, engine.getRevolutions());

        // Nie powinno zejść poniżej obrotów jałowych (1000)
        engine.revolutionsStepDown();
        engine.revolutionsStepDown();
        engine.revolutionsStepDown();
        assertEquals(1000, engine.getRevolutions());
    }
}