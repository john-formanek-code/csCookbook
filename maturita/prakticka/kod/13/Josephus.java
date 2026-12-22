import java.util.ArrayDeque;
import java.util.Queue;

public class Josephus {
    static int prezije(int n, int k) {
        Queue<Integer> kruh = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            kruh.add(i);
        }
        while (kruh.size() > 1) {
            for (int i = 1; i < k; i++) {
                kruh.add(kruh.remove());    // prošel, jde na konec
            }
            kruh.remove();                  // k-tý vypadává
        }
        return kruh.remove();
    }

    public static void main(String[] args) {
        System.out.println(prezije(6, 3));
        System.out.println(prezije(41, 3));
    }
}
