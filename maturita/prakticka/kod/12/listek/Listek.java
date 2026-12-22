public class Listek {
    private static int pocet = 0;       // jeden společný pro celou třídu
    private int cislo;                  // každý lístek má svoje

    public Listek() {
        pocet++;
        cislo = pocet;
    }

    public int getCislo() {
        return cislo;
    }

    public static int getPocet() {
        return pocet;
    }

    public static void main(String[] args) {
        System.out.println(Listek.getPocet());
        Listek a = new Listek();
        Listek b = new Listek();
        Listek c = new Listek();
        System.out.println(a.getCislo() + " " + b.getCislo() + " " + c.getCislo());
        System.out.println(Listek.getPocet());
    }
}
