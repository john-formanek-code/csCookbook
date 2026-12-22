import java.util.Arrays;

public class DalsiPermutace {
    static void prohod(int[] p, int i, int j) {
        int pom = p[i];
        p[i] = p[j];
        p[j] = pom;
    }

    static boolean dalsi(int[] p) {
        int i = p.length - 2;
        while (i >= 0 && p[i] >= p[i + 1]) i--;     // 1. zprava první menší než soused
        if (i < 0) return false;                    //    žádný není: poslední permutace
        int j = p.length - 1;
        while (p[j] <= p[i]) j--;                   // 2. zprava první větší než p[i]
        prohod(p, i, j);                            // 3. prohodit
        for (int a = i + 1, b = p.length - 1; a < b; a++, b--) {
            prohod(p, a, b);                        // 4. obrátit konec
        }
        return true;
    }

    public static void main(String[] args) {
        int[] p = { 2, 4, 5, 3, 1 };
        dalsi(p);
        System.out.println(Arrays.toString(p));
        int[] q = { 1, 2, 3 };
        do {
            System.out.print(Arrays.toString(q) + " ");
        } while (dalsi(q));
        System.out.println();
    }
}
