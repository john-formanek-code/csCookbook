interface Leta {
    default String pohyb() { return "letí"; }
}

interface Plave {
    default String pohyb() { return "plave"; }
}

public class Kachna implements Leta, Plave {
    @Override
    public String pohyb() {                 // bez téhle metody se nepřeloží
        return Leta.super.pohyb() + " a " + Plave.super.pohyb();
    }

    public static void main(String[] args) {
        System.out.println(new Kachna().pohyb());
    }
}
