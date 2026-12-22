import java.util.Arrays;

public class Komponenty {
    static int[][] matice = new int[8][8];
    static int[] komponenta = new int[8];       // 0 = zatím nezařazený

    static void projdi(int u, int cislo) {
        komponenta[u] = cislo;
        for (int v = 0; v < matice.length; v++) {
            if (matice[u][v] != 0 && komponenta[v] == 0) {
                projdi(v, cislo);
            }
        }
    }

    static int najdi() {
        int pocet = 0;
        for (int u = 0; u < matice.length; u++) {
            if (komponenta[u] == 0) {           // sem se žádný průchod nedostal
                pocet++;
                projdi(u, pocet);
            }
        }
        return pocet;
    }

    public static void main(String[] args) {
        int[][] hrany = { {1, 4}, {1, 5}, {4, 5}, {2, 6}, {6, 8}, {3, 8} };
        for (int[] h : hrany) {
            matice[h[0] - 1][h[1] - 1] = 1;     // uzly 1 až 8 leží na indexech 0 až 7
            matice[h[1] - 1][h[0] - 1] = 1;
        }
        System.out.println("počet komponent " + najdi());
        System.out.println(Arrays.toString(komponenta));
    }
}
