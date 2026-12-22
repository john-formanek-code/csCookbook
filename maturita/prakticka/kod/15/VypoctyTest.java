import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class VypoctyTest {
    @Test
    void beznaHodnota() {
        assertEquals(120, Vypocty.faktorial(5));
    }

    @Test
    void nejmensiHodnoty() {
        assertEquals(1, Vypocty.faktorial(0));
        assertEquals(1, Vypocty.faktorial(1));
    }

    @Test
    void zapornyVstupVyhodiVyjimku() {
        assertThrows(IllegalArgumentException.class, () -> Vypocty.faktorial(-1));
    }

    @Test
    void hraniceRozsahuInt() {
        assertEquals(479001600, Vypocty.faktorial(12));
        assertThrows(ArithmeticException.class, () -> Vypocty.faktorial(13));
    }
}
