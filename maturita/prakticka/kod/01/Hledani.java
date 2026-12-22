public class Hledani {
    static int kroky;      // hodnota I po skončení cyklu

    static boolean bezZarazky(int[] pole, int hledane) {
        boolean nalezeno = false;
        int i = 0;
        while (nalezeno == false && i < pole.length) {
            if (pole[i] == hledane) {
                nalezeno = true;
            }
            i++;
        }
        kroky = i;
        return nalezeno;
    }

    static boolean seZarazkou(int[] pole, int hledane) {
        int n = pole.length;
        int[] nPole = new int[n + 1];       // o jedno místo víc
        for (int i = 0; i < n; i++) {
            nPole[i] = pole[i];
        }
        nPole[n] = hledane;                 // zarážka
        boolean nalezeno = false;
        int i = 0;
        while (nalezeno == false) {
            if (nPole[i] == hledane) {
                nalezeno = true;
            }
            i++;
        }
        kroky = i;
        return i != n + 1;                  // n + 1 = našla se jen zarážka
    }

    public static void main(String[] args) {
        int[] pole = { 4, 7, 1, 9 };
        for (int h : new int[] { 4, 1, 9, 5 }) {
            System.out.print(h + ": bez zarážky " + bezZarazky(pole, h) + ", I = " + kroky);
            System.out.println("; se zarážkou " + seZarazkou(pole, h) + ", I = " + kroky);
        }
        System.out.println("prázdné pole: " + bezZarazky(new int[0], 5) + " " + seZarazkou(new int[0], 5));
    }
}
