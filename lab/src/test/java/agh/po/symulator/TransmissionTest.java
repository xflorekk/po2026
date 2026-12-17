package agh.po.symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransmissionTest {

    @Test
    void testShiftUpWithClutchPressed() throws Exception {
        Clutch clutch = new Clutch("Valeo", "Standard", 350, 6);
        Transmission transmission = new Transmission("Fiat", "4-biegowa", 900, 28, 4, clutch);

        assertEquals(0, transmission.getGear());

        clutch.clutchPress();
        transmission.shiftUp();
        assertEquals(1, transmission.getGear());

        transmission.shiftUp();
        assertEquals(2, transmission.getGear());
    }

    @Test
    void testShiftDownAndLimits() throws Exception {
        Clutch clutch = new Clutch("LuK", "Dwumasowe", 1600, 14);
        Transmission transmission = new Transmission("ZF", "5-biegowa", 4000, 45, 5, clutch);

        clutch.clutchPress();
        transmission.shiftDown();
        assertEquals(-1, transmission.getGear());

        // Nie powinno zejść poniżej biegu wstecznego (-1)
        transmission.shiftDown();
        assertEquals(-1, transmission.getGear());
    }

    @Test
    void testShiftWithoutClutchThrowsException() {
        Clutch clutch = new Clutch("Valeo", "Standard", 350, 6);
        Transmission transmission = new Transmission("Fiat", "4-biegowa", 900, 28, 4, clutch);

        assertThrows(Exception.class, transmission::shiftUp);
        assertThrows(Exception.class, transmission::shiftDown);
    }
}