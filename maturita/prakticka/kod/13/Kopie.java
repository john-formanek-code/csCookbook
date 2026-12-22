import java.util.Arrays;

public class Kopie {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3 };
        int[] b = a;                        // druhá proměnná, totéž pole
        int[] c = Arrays.copyOf(a, a.length);   // nové pole se stejnými hodnotami

        b[0] = 99;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(c));

        int[] d = { 99, 2, 3 };
        System.out.println(a == b);
        System.out.println(a == d);
        System.out.println(Arrays.equals(a, d));
    }
}
