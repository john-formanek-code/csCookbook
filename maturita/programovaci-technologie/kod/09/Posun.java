import java.util.Arrays;

public class Posun {
    // pole má víc míst než prvků, pocet říká, kolik je jich obsazených
    static int vloz(int[] pole, int pocet, int index, int hodnota) {
        for (int i = pocet; i > index; i--) {       // odzadu
            pole[i] = pole[i - 1];
        }
        pole[index] = hodnota;
        return pocet + 1;
    }

    static int smaz(int[] pole, int pocet, int index) {
        for (int i = index; i < pocet - 1; i++) {   // odpředu
            pole[i] = pole[i + 1];
        }
        return pocet - 1;
    }

    public static void main(String[] args) {
        int[] pole = { 4, 7, 9, 12, 0, 0 };
        int pocet = 4;

        pocet = vloz(pole, pocet, 1, 5);
        System.out.println(Arrays.toString(pole) + " pocet = " + pocet);
        pocet = smaz(pole, pocet, 0);
        System.out.println(Arrays.toString(pole) + " pocet = " + pocet);

        int[] spatne = { 4, 7, 9, 12, 0, 0 };
        for (int i = 1; i < 4; i++) spatne[i + 1] = spatne[i];      // posun ve špatném pořadí
        System.out.println(Arrays.toString(spatne));
    }
}
