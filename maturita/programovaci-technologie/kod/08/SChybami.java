import java.io.*;

public class SChybami {
    static void opisSpatne(String vstup, String vystup) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(vstup));
        BufferedWriter bw = new BufferedWriter(new FileWriter(vystup));
        while (br.readLine() != null) {
            bw.write(br.readLine() + "\n");
        }
    }

    static void opis(String vstup, String vystup) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(vstup));
             BufferedWriter bw = new BufferedWriter(new FileWriter(vystup))) {
            String radek;
            while ((radek = br.readLine()) != null) {
                bw.write(radek + "\n");
            }
        }
    }

    public static void main(String[] args) throws IOException {
        opisSpatne("cisla.txt", "spatne.txt");
        System.out.println("špatně, bajtů ve výstupu: " + new File("spatne.txt").length());
        opis("cisla.txt", "dobre.txt");
        System.out.println("dobře, bajtů ve výstupu: " + new File("dobre.txt").length());
    }
}
