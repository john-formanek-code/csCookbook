import java.util.Arrays;

public class Bubble {
    static void serad(int[] a) {
        int n = a.length;
        for (int i = 0; i <= n - 2; i++) {              // I = 0, N-2, 1
            for (int j = 0; j <= n - 2 - i; j++) {      // J = 0, N-2-I, 1
                if (a[j] > a[j + 1]) {
                    int pom = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = pom;
                }
            }
        }
    }

    public static void main(String[] args) {
        for (int[] a : new int[][] { { 5, 2, 4, 1 }, { 1, 2, 3 }, { 3, 2, 1 }, { 7 }, {} }) {
            serad(a);
            System.out.println(Arrays.toString(a));
        }
    }
}
