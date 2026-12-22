import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class RuznaCisla {
    static Set<Integer> losuj(int kolik, int mez, Random rd) {
        Set<Integer> cisla = new HashSet<>();
        while (cisla.size() < kolik) {
            cisla.add(rd.nextInt(mez));     // opakované číslo množina nepřidá
        }
        return cisla;
    }

    static int slozCislo(int tisice, int stovky, int desitky, int jednotky) {
        return tisice * 1000 + stovky * 100 + desitky * 10 + jednotky;
    }

    public static void main(String[] args) {
        System.out.println(losuj(23, 10000, new Random()).size());
        System.out.println(slozCislo(4, 0, 7, 2));
        System.out.println(slozCislo(0, 0, 3, 5));
    }
}
