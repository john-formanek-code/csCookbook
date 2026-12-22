import java.util.HashMap;
import java.util.Map;

public class KlicVMape {
    static class BodBez {                   // má equals, ale chybí hashCode
        final int x, y;
        BodBez(int x, int y) { this.x = x; this.y = y; }
        @Override
        public boolean equals(Object o) {
            return o instanceof BodBez && ((BodBez) o).x == x && ((BodBez) o).y == y;
        }
    }

    public static void main(String[] args) {
        Map<BodBez, String> spatna = new HashMap<>();
        spatna.put(new BodBez(3, 4), "poklad");
        System.out.println(new BodBez(3, 4).equals(new BodBez(3, 4)));
        System.out.println(spatna.get(new BodBez(3, 4)));

        Map<Bod, String> dobra = new HashMap<>();
        dobra.put(new Bod(3, 4), "poklad");
        System.out.println(dobra.get(new Bod(3, 4)));
    }
}
