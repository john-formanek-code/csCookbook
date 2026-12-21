import java.util.Random;

public class Array {
    public static void main(String[] args) {
        int[] pole = new int[1000];
        Random rand = new Random();

        for (int i = 0; i < pole.length; i++) {
            pole[i] = rand.nextInt(1001) - 500;
        }

        int min = pole[0];
        int max = pole[0];
        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 1; i < pole.length; i++) {
            if (pole[i] < min) {
                min = pole[i];
                minIndex = i;
            }
            if (pole[i] > max) {
                max = pole[i];
                maxIndex = i;
            }
        }

        System.out.println("Minimum:");
        System.out.println("Hodnota: " + min + ", Index: " + minIndex);

        System.out.println("Maximum:");
        System.out.println("Hodnota: " + max + ", Index: " + maxIndex);
    }
}
