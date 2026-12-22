import java.util.Arrays;

public class PruchodPolem {
    public static void main(String[] args) {
        int[] pole = { 10, 55, 66, 15, 73 };

        for (int x : pole) {
            x = 0;                          // mění jen pomocnou proměnnou x
        }
        System.out.println(Arrays.toString(pole));

        for (int i = 0; i < pole.length; i++) {
            if (pole[i] < 20) {
                pole[i] *= pole[i];         // mění prvek v poli
            }
        }
        System.out.println(Arrays.toString(pole));
    }
}
