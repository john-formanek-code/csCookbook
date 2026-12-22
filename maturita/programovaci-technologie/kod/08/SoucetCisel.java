import java.io.*;

public class SoucetCisel {
    static int soucet(String cesta) throws IOException {
        int soucet = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(cesta))) {   // otevření
            String radek;
            while ((radek = br.readLine()) != null) {       // null = konec souboru
                soucet += Integer.parseInt(radek.trim());   // text na číslo
            }
        }                                                   // zavření
        return soucet;
    }

    public static void main(String[] args) {
        try {
            System.out.println("Součet: " + soucet("cisla.txt"));
            System.out.println("Součet: " + soucet("neni.txt"));
        } catch (IOException e) {
            System.out.println("Soubor nejde přečíst: " + e.getClass().getSimpleName());
        }
    }
}
