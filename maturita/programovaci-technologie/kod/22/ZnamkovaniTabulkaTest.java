import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ZnamkovaniTabulkaTest {
    @ParameterizedTest                      // spustí se pro každý řádek (místo @Test)
    @CsvSource({ "0, 5", "39, 5", "40, 4", "59, 4", "60, 3",
                 "74, 3", "75, 2", "89, 2", "90, 1", "100, 1" })
    void vsechnyHranice(int body, int ocekavanaZnamka) {
        assertEquals(ocekavanaZnamka, Znamkovani.znamka(body));
    }
}
