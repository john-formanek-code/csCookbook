public class Manazer extends Zamestnanec {
    // jen to, co předek nemá
    private String oddeleni;

    public Manazer(String jmeno, int vek, double plat, String oddeleni) {
        super(jmeno, vek, plat);        // konstruktor předka, první příkaz
        this.oddeleni = oddeleni;
    }

    @Override
    public void vypisInfo() {
        super.vypisInfo();              // nejdřív společná část
        System.out.println("  oddělení: " + oddeleni);
    }

    public static void main(String[] args) {
        Zamestnanec z = new Zamestnanec("Karel Dub", 35, 38000);
        Manazer m = new Manazer("Jana Malá", 48, 62000, "IT");
        z.vypisInfo();
        m.vypisInfo();
        System.out.println(m.getJmeno());   // zděděná metoda
    }
}
