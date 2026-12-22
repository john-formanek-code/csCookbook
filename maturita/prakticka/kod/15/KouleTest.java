import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class KouleTest {
    private Koule koule;

    @BeforeEach
    void priprava() {
        koule = new Koule(2.5);                       // čerstvý objekt pro každý test
    }

    @Test
    void povrchSToleranci() {
        assertEquals(78.54, koule.povrch(), 0.01);    // očekávané, skutečné, tolerance
    }

    @Test
    void neplatnyPolomerSeNahradiJednickou() {
        assertEquals(1, new Koule(-4).getPolomer());
        assertEquals(1, new Koule(0).getPolomer());
    }
}
