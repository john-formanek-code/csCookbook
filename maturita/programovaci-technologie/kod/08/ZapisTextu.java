import java.io.*;
import java.nio.file.*;

public class ZapisTextu {
    static void pridej(String cesta, String radek) throws IOException {
        // true = připisuj na konec, bez něj by se starý obsah smazal
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(cesta, true))) {
            bw.write(radek);
            bw.newLine();
        }                       // zavření dopíše zbytek bufferu na disk
    }

    public static void main(String[] args) throws IOException {
        Files.deleteIfExists(Path.of("denik.txt"));
        pridej("denik.txt", "pondělí");
        pridej("denik.txt", "úterý");
        System.out.println(Files.readAllLines(Path.of("denik.txt")));
    }
}
