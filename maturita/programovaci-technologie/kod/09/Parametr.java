import java.util.Arrays;

public class Parametr {
    static void zdvojnasob(int[] p) {
        for (int i = 0; i < p.length; i++) {
            p[i] = 2 * p[i];
        }
    }

    static void nahrad(int[] p) {
        p = new int[] { 0, 0, 0 };          // přesměruje jen vlastní kopii odkazu
    }

    public static void main(String[] args) {
        int[] data = { 1, 2, 3 };
        zdvojnasob(data);
        System.out.println(Arrays.toString(data));
        nahrad(data);
        System.out.println(Arrays.toString(data));
    }
}
