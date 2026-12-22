import java.util.ArrayList;
import java.util.List;

/** Společná data pro ukázky kapitoly: neorientovaný ohodnocený graf s uzly A až G. */
public class Graf {
    static final int[][] VAHY = {       // 0 = hrana neexistuje
        //A   B   C   D   E   F   G
        { 0, 10,  9,  0,  0,  0,  0 },  // A
        {10,  0,  7, 11,  6,  0,  0 },  // B
        { 9,  7,  0,  0,  0,  3,  0 },  // C
        { 0, 11,  0,  0,  1,  2,  4 },  // D
        { 0,  6,  0,  1,  0,  0,  0 },  // E
        { 0,  0,  3,  2,  0,  0,  8 },  // F
        { 0,  0,  0,  4,  0,  8,  0 }   // G
    };

    static List<List<Integer>> naSeznam(int[][] matice) {
        List<List<Integer>> sousedi = new ArrayList<>();
        for (int u = 0; u < matice.length; u++) {
            sousedi.add(new ArrayList<>());
            for (int v = 0; v < matice.length; v++) {
                if (matice[u][v] != 0) {
                    sousedi.get(u).add(v);
                }
            }
        }
        return sousedi;
    }

    static char pismeno(int uzel) {     // 0 -> A, 1 -> B, ...
        return (char) ('A' + uzel);
    }
}
