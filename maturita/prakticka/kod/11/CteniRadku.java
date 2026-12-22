import java.io.*;
import java.nio.charset.StandardCharsets;

public class CteniRadku {
    static int pocetZaznamu(String cesta) throws IOException {
        int pocet = 0;
        try (BufferedReader br = new BufferedReader(
                new FileReader(cesta, StandardCharsets.UTF_8))) {
            String radek;
            while ((radek = br.readLine()) != null) {   // null = konec souboru
                if (radek.isBlank()) continue;          // prázdný řádek přeskoč
                pocet++;                                // sem patří zpracování
            }
        }                                               // tady se soubor sám zavře
        return pocet;
    }

    public static void main(String[] args) {
        for (String cesta : new String[] { "mereni.txt", "neni.txt" }) {
            try {
                System.out.println(cesta + ": " + pocetZaznamu(cesta));
            } catch (FileNotFoundException e) {         // potomek jde první
                System.out.println("Soubor nejde otevřít: " + new File(cesta).getName());
            } catch (IOException e) {
                System.out.println("Chyba při čtení: " + e.getMessage());
            }
        }
    }
}
