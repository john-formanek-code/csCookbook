public class KozaVlkZeli {
    // true = levý břeh, false = pravý břeh
    boolean koza = true, vlk = true, zeli = true, prevoznik = true;

    String stav() {
        if (koza == vlk && prevoznik != koza) return "Vlk sežral kozu";
        if (koza == zeli && prevoznik != koza) return "Koza sežrala zelí";
        if (!koza && !vlk && !zeli) return "Výhra";
        return "hraje se";
    }

    // převezme jen to, co je na stejném břehu jako převozník
    void prevez(String co) {
        if (co.equals("koza") && koza == prevoznik) koza = !koza;
        if (co.equals("vlk") && vlk == prevoznik) vlk = !vlk;
        if (co.equals("zelí") && zeli == prevoznik) zeli = !zeli;
        prevoznik = !prevoznik;
    }

    static String breh(boolean vlevo) {
        return vlevo ? "L" : "P";
    }

    public static void main(String[] args) {
        KozaVlkZeli hra = new KozaVlkZeli();
        for (String co : new String[]{"koza", "nic", "vlk", "koza", "zelí", "nic", "koza"}) {
            hra.prevez(co);
            System.out.println(co + ": koza " + breh(hra.koza) + ", vlk " + breh(hra.vlk)
                    + ", zelí " + breh(hra.zeli) + ", převozník " + breh(hra.prevoznik)
                    + " -> " + hra.stav());
        }
        KozaVlkZeli spatne = new KozaVlkZeli();
        spatne.prevez("vlk");
        System.out.println("první vlk -> " + spatne.stav());
    }
}
