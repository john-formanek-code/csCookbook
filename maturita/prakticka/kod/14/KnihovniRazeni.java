import java.util.Arrays;

public class KnihovniRazeni {
    public static void main(String[] args) {
        int[] cisla = { 40, 7, 15, 100, 23 };
        System.out.println(Arrays.binarySearch(cisla, 40) >= 0);   // neseřazené pole: výsledku nevěř

        Arrays.sort(cisla);
        System.out.println(Arrays.toString(cisla));
        System.out.println(Arrays.binarySearch(cisla, 23));
        System.out.println(Arrays.binarySearch(cisla, 20));

        String[] texty = { "40", "7", "15", "100", "23" };
        Arrays.sort(texty);
        System.out.println(Arrays.toString(texty));
    }
}
