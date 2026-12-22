public class Jarnik {
    static int jarnik(int[][] vahy, int start) {
        int n = vahy.length;
        boolean[] vKostre = new boolean[n];
        vKostre[start] = true;
        int soucet = 0;
        for (int krok = 1; krok < n; krok++) {              // kostra má n - 1 hran
            int nejU = -1;
            int nejV = -1;
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (vKostre[u] && !vKostre[v] && vahy[u][v] != 0
                            && (nejU == -1 || vahy[u][v] < vahy[nejU][nejV])) {
                        nejU = u;
                        nejV = v;
                    }
                }
            }
            if (nejU == -1) {
                return -1;                                  // graf není souvislý
            }
            vKostre[nejV] = true;
            int vaha = vahy[nejU][nejV];
            soucet += vaha;
            System.out.println(Graf.pismeno(nejU) + "" + Graf.pismeno(nejV) + " " + vaha);
        }
        return soucet;
    }

    public static void main(String[] args) {
        System.out.println("váha kostry " + jarnik(Graf.VAHY, 0));
    }
}
