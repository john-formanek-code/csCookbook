import java.io.*;
import java.nio.charset.StandardCharsets;

public class VadneRadky {
    static String zpracuj(BufferedReader br) throws IOException {
        int cislo = 0, dobre = 0, vadne = 0;
        double soucet = 0;
        String radek;
        while ((radek = br.readLine()) != null) {
            cislo++;                                    // počítej i prázdné řádky
            if (radek.isBlank()) continue;
            try {
                soucet += RozborRadku.teplota(radek);
                dobre++;                                // sem se vadný řádek nedostane
            } catch (IllegalArgumentException e) {      // chytá i NumberFormatException
                vadne++;
                System.err.println("Řádek " + cislo + ": " + e.getMessage());
            }
        }
        return "platných " + dobre + ", vadných " + vadne + ", součet " + soucet;
    }

    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(
                new FileReader("mereni.txt", StandardCharsets.UTF_8))) {
            System.out.println(zpracuj(br));
        }
    }
}
