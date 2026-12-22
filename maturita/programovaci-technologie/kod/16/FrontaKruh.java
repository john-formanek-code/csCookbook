public class FrontaKruh {
    private int[] data = new int[4];
    private int zacatek = 0;        // index prvního prvku
    private int pocet = 0;

    public void add(int value) {
        if (pocet == data.length) {
            throw new IllegalStateException("Fronta je plná");
        }
        data[(zacatek + pocet) % data.length] = value;
        pocet++;
    }

    public int remove() {
        if (pocet == 0) {
            throw new IllegalStateException("Fronta je prázdná");
        }
        int value = data[zacatek];
        zacatek = (zacatek + 1) % data.length;
        pocet--;
        return value;
    }

    public static void main(String[] args) {
        FrontaKruh f = new FrontaKruh();
        for (int i = 1; i <= 4; i++) f.add(i);
        System.out.print(f.remove() + " " + f.remove() + " | ");
        f.add(5);                   // uloží se na uvolněný index 0
        f.add(6);
        System.out.print(java.util.Arrays.toString(f.data) + " | ");
        while (f.pocet > 0) System.out.print(f.remove() + " ");
        System.out.println();
    }
}
