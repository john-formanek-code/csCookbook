public class Hledani {
    static boolean naivni(int[] data, int hledane) {
        boolean vysledek = false;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == hledane) {
                vysledek = true;        // zapamatuje si nález, ale hledá dál
            }
        }
        return vysledek;
    }

    static boolean bezZarazky(int[] data, int hledane) {
        boolean vysledek = false;
        int i = 0;
        while ((vysledek == false) && (i < data.length)) {
            if (data[i] == hledane) {
                vysledek = true;
            }
            i++;
        }
        return vysledek;
    }

    static boolean seZarazkou(int[] data, int hledane) {
        int[] novaData = new int[data.length + 1];
        for (int i = 0; i < data.length; i++) {
            novaData[i] = data[i];
        }
        novaData[data.length] = hledane;    // zarážka

        boolean vysledek = false;
        int i = 0;
        while (vysledek == false) {         // mez pole se netestuje
            if (novaData[i] == hledane) {
                vysledek = true;
            }
            i++;
        }
        return i != novaData.length;        // zastavila nás až zarážka?
    }

    static int index(int[] data, int hledane) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == hledane) return i;
        }
        return -1;                          // -1 není platný index
    }

    public static void main(String[] args) {
        int[] pole = { 3, 7, 4, 10, 9, 6, 1, 8, 5, 2 };
        for (int x : new int[] { 6, 2, 11 }) {
            System.out.println(x + ": " + naivni(pole, x) + " " + bezZarazky(pole, x)
                    + " " + seZarazkou(pole, x) + ", index " + index(pole, x));
        }
    }
}
