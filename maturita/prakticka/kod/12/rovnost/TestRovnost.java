import java.util.HashSet;
import java.util.Set;

public class TestRovnost {
    public static void main(String[] args) {
        Pozice p = new Pozice(1, 5);
        Pozice q = new Pozice(1, 5);
        System.out.println((p == q) + " " + p.equals(q));

        PoziceBez r = new PoziceBez(1, 5);
        PoziceBez s = new PoziceBez(1, 5);
        System.out.println((r == s) + " " + r.equals(s));

        Set<Pozice> obsazene = new HashSet<>();
        System.out.println(obsazene.add(p) + " " + obsazene.add(q));

        Set<PoziceBez> bez = new HashSet<>();
        System.out.println(bez.add(r) + " " + bez.add(s));
    }
}
