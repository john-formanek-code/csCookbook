public class Cetnosti {
    static int[] spocitej(int[] soucty) {
        int[] pocet = new int[19];          // indexy 0 až 18, použijí se 3 až 18
        for (int s : soucty) {
            pocet[s]++;                     // hodnota je zároveň index
        }
        return pocet;
    }

    static void nejcastejsi(int[] pocet) {
        int max = 0;
        for (int p : pocet) {
            if (p > max) max = p;
        }
        for (int i = 0; i < pocet.length; i++) {
            if (pocet[i] == max) System.out.println("nejčastěji: " + i + " (" + max + "x)");
        }
    }

    public static void main(String[] args) {
        int[] soucty = { 10, 7, 11, 10, 14, 11, 9, 10, 11, 7 };
        int[] pocet = spocitej(soucty);
        for (int i = 3; i <= 18; i++) {
            if (pocet[i] > 0) System.out.println(i + ": " + pocet[i]);
        }
        nejcastejsi(pocet);
    }
}
