import java.io.*;
import java.nio.file.*;

public class TextBinarne {
    static void uloz(int cislo) throws IOException {
        try (FileWriter text = new FileWriter("cislo.txt")) {
            text.write(Integer.toString(cislo));    // číslice jako znaky
        }
        try (DataOutputStream bin = new DataOutputStream(
                new FileOutputStream("cislo.dat"))) {
            bin.writeInt(cislo);                    // čtyři bajty typu int
        }
    }

    static void vypis(String soubor) throws IOException {
        byte[] data = Files.readAllBytes(Path.of(soubor));
        System.out.print(soubor + ", bajtů " + data.length + ":");
        for (byte b : data) System.out.printf(" %02X", b);
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        for (int cislo : new int[] { 7, 1234567 }) {
            uloz(cislo);
            System.out.println(cislo);
            vypis("cislo.txt");
            vypis("cislo.dat");
        }
    }
}
