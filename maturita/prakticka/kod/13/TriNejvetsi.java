import java.util.Arrays;

public class TriNejvetsi {
    static int[] triNejvetsi(int[] pole, boolean ruzne) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;
        for (int x : pole) {
            if (ruzne && (x == max1 || x == max2 || x == max3)) continue;
            if (x > max1) {
                max3 = max2;            // staré hodnoty sestoupí
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }
        }
        return new int[] { max1, max2, max3 };
    }

    public static void main(String[] args) {
        int[] pole = { 12, 45, 7, 45, 30 };
        System.out.println(Arrays.toString(triNejvetsi(pole, false)));
        System.out.println(Arrays.toString(triNejvetsi(pole, true)));
        System.out.println(Arrays.toString(triNejvetsi(new int[] { -5, -1, -9 }, false)));
    }
}
