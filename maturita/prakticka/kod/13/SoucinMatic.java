import java.util.Arrays;

public class SoucinMatic {
    static int[][] soucin(int[][] a, int[][] b) {
        if (a[0].length != b.length) {
            throw new IllegalArgumentException("sloupců A není jako řádků B");
        }
        int[][] c = new int[a.length][b[0].length];
        for (int r = 0; r < a.length; r++) {
            for (int s = 0; s < b[0].length; s++) {
                for (int k = 0; k < b.length; k++) {
                    c[r][s] += a[r][k] * b[k][s];
                }
            }
        }
        return c;
    }

    public static void main(String[] args) {
        int[][] a = { { 1, 2 }, { 3, 4 } };
        int[][] b = { { 5, 6, 7 }, { 8, 9, 10 } };
        System.out.println(Arrays.deepToString(soucin(a, b)));
        try {
            soucin(b, a);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
