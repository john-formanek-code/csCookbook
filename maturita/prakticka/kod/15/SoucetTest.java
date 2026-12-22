import static org.junit.jupiter.api.Assertions.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import org.junit.jupiter.api.Test;

class SoucetTest {
    static int soucet(BufferedReader vstup) throws IOException {
        int s = 0;
        String radek;
        while ((radek = vstup.readLine()) != null) {
            if (!radek.isBlank()) s += Integer.parseInt(radek.trim());
        }
        return s;
    }

    @Test
    void prazdnyRadekSePreskoci() throws IOException {
        BufferedReader vstup = new BufferedReader(new StringReader("5\n\n-2\n"));
        assertEquals(3, soucet(vstup));
    }
}
