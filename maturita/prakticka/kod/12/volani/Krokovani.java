public class Krokovani {
    static void popis(Zvire z) {
        System.out.print("popis zvířete: ");
        z.ozviSe();
    }

    static void popis(Pes p) {
        System.out.print("popis psa: ");
        p.ozviSe();
    }

    public static void main(String[] args) {
        Zvire a = new Pes();
        a.ozviSe();
        popis(a);
        popis(new Pes());
        if (a instanceof Pes) {
            Pes p = (Pes) a;
            p.aportuj();
        }
        Zvire b = new Zvire();
        System.out.println(b instanceof Pes);
        try {
            Pes p = (Pes) b;
        } catch (ClassCastException e) {
            System.out.println("zvíře není pes");
        }
    }
}
