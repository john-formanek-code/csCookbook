import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class Zapis {
    static void uloz(String cesta, boolean pridat) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(cesta, StandardCharsets.UTF_8, pridat))) {
            bw.write("počet: " + 65);
            bw.newLine();
            bw.write(65);                       // pozor, zapíše znak s kódem 65
            bw.newLine();
        }                                       // zavření dopíše zbytek z bufferu
    }

    public static void main(String[] args) throws IOException {
        uloz("vystup.txt", false);              // false: soubor vznikne znovu
        System.out.println(Files.readAllLines(Path.of("vystup.txt")));
        uloz("vystup.txt", true);               // true: připíše na konec
        System.out.println(Files.readAllLines(Path.of("vystup.txt")));
    }
}
