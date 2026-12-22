import java.util.Arrays;
import java.util.Scanner;

public class BlokyCisel {
    static int[] nactiPole(Scanner sc, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("záporný počet prvků " + n);
        }
        int[] pole = new int[n];
        for (int i = 0; i < n; i++) {
            if (!sc.hasNextInt()) {             // podívá se, ale nic nepřečte
                throw new IllegalArgumentException("čekám " + n + " čísel, je jich " + i);
            }
            pole[i] = sc.nextInt();
        }
        return pole;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner("5 3\n1 2 3 4 5\n3 4\n1 5 7\n4 9\n1 2 x 4\n");
        try {
            while (sc.hasNextInt()) {
                int n = sc.nextInt();
                int hledane = sc.nextInt();
                System.out.println("hledám " + hledane + " v " + Arrays.toString(nactiPole(sc, n)));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("chyba: " + e.getMessage());
        }
    }
}
