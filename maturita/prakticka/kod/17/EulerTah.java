public class EulerTah {
    static int[][] matice = new int[5][5];
    static String tah = "";

    static void projdi(int u) {
        for (int v = 0; v < matice.length; v++) {
            if (matice[u][v] != 0) {
                matice[u][v] = 0;           // hranu smaž, podruhé se nepoužije
                matice[v][u] = 0;
                projdi(v);
            }
        }
        tah = (u + 1) + " " + tah;          // zapisuje se až při návratu
    }

    public static void main(String[] args) {
        int[][] hrany = { {1, 2}, {1, 3}, {1, 4}, {2, 3}, {2, 4}, {3, 4}, {3, 5}, {4, 5} };
        for (int[] h : hrany) {             // domeček jedním tahem
            matice[h[0] - 1][h[1] - 1] = 1;
            matice[h[1] - 1][h[0] - 1] = 1;
        }
        projdi(0);
        System.out.println(tah);
    }
}
