import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SerazenaData {
    static class Uzel {
        int value;
        Uzel levy, pravy;
        Uzel(int value) { this.value = value; }
    }

    static void vloz(Uzel u, int x) {               // u je na začátku kořen
        while (true) {
            if (x < u.value) {
                if (u.levy == null) { u.levy = new Uzel(x); return; }
                u = u.levy;                         // obsazeno, o patro níž
            } else {
                if (u.pravy == null) { u.pravy = new Uzel(x); return; }
                u = u.pravy;
            }
        }
    }

    static Uzel strom(List<Integer> cisla) {
        Uzel koren = new Uzel(cisla.get(0));
        for (int x : cisla.subList(1, cisla.size())) vloz(koren, x);
        return koren;
    }

    static int vyska(Uzel koren) {                      // jde patro po patru
        List<Uzel> patro = List.of(koren);
        int vyska = -1;
        while (!patro.isEmpty()) {
            List<Uzel> dalsi = new ArrayList<>();
            for (Uzel u : patro) {
                if (u.levy != null) dalsi.add(u.levy);
                if (u.pravy != null) dalsi.add(u.pravy);
            }
            patro = dalsi;
            vyska++;
        }
        return vyska;
    }

    public static void main(String[] args) {
        System.out.printf("%8s %10s %10s %12s%n", "čísel", "seřazená", "zamíchaná", "nejmenší");
        for (int n : new int[] { 7, 1000, 10000 }) {
            List<Integer> cisla = new ArrayList<>();
            for (int i = 1; i <= n; i++) cisla.add(i);
            int serazena = vyska(strom(cisla));
            Collections.shuffle(cisla, new Random(16));
            int nejmensi = (int) (Math.log(n) / Math.log(2));       // zaokrouhleno dolů
            System.out.printf("%8d %10d %10d %12d%n", n, serazena, vyska(strom(cisla)), nejmensi);
        }
    }
}
