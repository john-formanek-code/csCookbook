import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ZnamkovaniTest {
    @Test
    void beznaHodnota() {
        assertEquals(2, Znamkovani.znamka(80));
    }

    @Test
    void hraniceJednicky() {
        assertEquals(1, Znamkovani.znamka(90));
        assertEquals(2, Znamkovani.znamka(89));
    }

    @Test
    void krajeRozsahu() {
        assertEquals(5, Znamkovani.znamka(0));
        assertEquals(1, Znamkovani.znamka(100));
    }

    @Test
    void bodyMimoRozsah() {
        assertThrows(IllegalArgumentException.class, () -> Znamkovani.znamka(-1));
        assertThrows(IllegalArgumentException.class, () -> Znamkovani.znamka(101));
    }
}
