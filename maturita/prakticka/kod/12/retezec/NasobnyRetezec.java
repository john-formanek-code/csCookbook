public class NasobnyRetezec {
    // atributy
    private int kolik;
    private String s;

    // konstruktor
    public NasobnyRetezec(int kolik, String s) {
        if (kolik < 0) {
            throw new IllegalArgumentException("Počet nesmí být záporný");
        }
        this.kolik = kolik;
        this.s = s;
    }

    @Override
    public String toString() {
        return kolik + "x" + s;
    }

    public void vytiskni() {
        for (int i = 0; i < kolik; i++) {
            System.out.print(s);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        NasobnyRetezec r = new NasobnyRetezec(3, "Ahoj");
        System.out.println(r);          // sám zavolá toString()
        r.vytiskni();
        new NasobnyRetezec(0, "Ahoj").vytiskni();   // prázdný řádek
        try {
            new NasobnyRetezec(-1, "Ahoj");
        } catch (IllegalArgumentException e) {
            System.out.println("Chyba: " + e.getMessage());
        }
    }
}
