import java.io.*;

public class PrumerTeplot {
    static double prumer(String cesta) throws IOException {
        double soucet = 0;
        int pocet = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(cesta))) {
            String radek;
            while ((radek = br.readLine()) != null) {
                String[] casti = radek.split(";");          // město a teplota
                try {
                    soucet += Double.parseDouble(casti[1].replace(',', '.'));
                    pocet++;
                } catch (NumberFormatException e) {         // přeskočí jen tento řádek
                    System.err.println("Vadný řádek: " + radek);
                }
            }
        }
        return soucet / pocet;
    }

    public static void main(String[] args) throws IOException {
        System.out.println("Průměr: " + prumer("teploty.txt"));
    }
}
