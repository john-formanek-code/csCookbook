public class MujSeznam {
    private int[] pole = new int[4];
    private int pocet = 0;

    public void pridej(int x) {
        if (pocet == pole.length) zvetsi();
        pole[pocet++] = x;
    }

    public void vloz(int index, int x) {
        if (pocet == pole.length) zvetsi();
        for (int i = pocet; i > index; i--) {
            pole[i] = pole[i - 1];              // posun o jedno místo doprava
        }
        pole[index] = x;
        pocet++;
    }

    private void zvetsi() {
        int[] vetsi = new int[pole.length * 3 / 2];
        for (int i = 0; i < pocet; i++) {
            vetsi[i] = pole[i];                 // všechno se překopíruje
        }
        pole = vetsi;
    }

    public static void main(String[] args) {
        MujSeznam s = new MujSeznam();
        for (int x = 10; x <= 50; x += 10) {
            s.pridej(x);
            System.out.println(x + ": prvků " + s.pocet + ", délka pole " + s.pole.length);
        }
        s.vloz(0, 5);
        for (int i = 0; i < s.pocet; i++) System.out.print(s.pole[i] + " ");
        System.out.println();
    }
}
