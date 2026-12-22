import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class NsdTest {
    @ParameterizedTest
    @CsvSource({ "778, 84, 2", "84, 778, 2", "7, 5, 1", "9, 0, 9" })
    void tabulkaPripadu(int a, int b, int ocekavam) {
        assertEquals(ocekavam, Nsd.nsd(a, b));
    }

    @Test
    void rekurzeICyklusSeShoduji() {
        for (int a = 0; a <= 60; a++) {
            for (int b = 0; b <= 60; b++) {
                assertEquals(Nsd.nsdCyklem(a, b), Nsd.nsd(a, b), a + ", " + b);
            }
        }
    }
}
