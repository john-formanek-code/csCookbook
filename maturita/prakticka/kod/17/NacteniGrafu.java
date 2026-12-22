import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class NacteniGrafu {
    static int[][] nacti(String soubor) throws FileNotFoundException {
        try (Scanner sc = new Scanner(new File(soubor))) {
            int n = sc.nextInt();               // počet uzlů
            int m = sc.nextInt();               // počet hran
            int[][] matice = new int[n][n];     // samé nuly = zatím žádná hrana
            for (int i = 0; i < m; i++) {
                int u = sc.next().charAt(0) - 'A';
                int v = sc.next().charAt(0) - 'A';
                int vaha = sc.nextInt();
                matice[u][v] = vaha;
                matice[v][u] = vaha;            // u orientovaného grafu vynech
            }
            return matice;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        int[][] matice = nacti("graf.txt");
        for (int u = 0; u < matice.length; u++) {
            String radek = Graf.pismeno(u) + ":";
            int stupen = 0;
            for (int v = 0; v < matice.length; v++) {
                if (matice[u][v] != 0) {
                    radek += " " + Graf.pismeno(v) + "(" + matice[u][v] + ")";
                    stupen++;
                }
            }
            System.out.println(radek + "  stupeň " + stupen);
        }
    }
}
