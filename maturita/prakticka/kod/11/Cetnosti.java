import java.util.*;

public class Cetnosti {
    static int[] cetnostSouctu(int[] soucty) {
        int[] cetnost = new int[19];            // indexy 0 až 18, použijí se 3 až 18
        for (int s : soucty) {
            cetnost[s]++;                       // hodnota je rovnou index
        }
        return cetnost;
    }

    static Map<Character, Integer> cetnostZnaku(String text) {
        Map<Character, Integer> mapa = new TreeMap<>();
        for (char c : text.toCharArray()) {
            Integer dosud = mapa.get(c);        // null, když znak ještě nebyl
            mapa.put(c, dosud == null ? 1 : dosud + 1);
        }
        return mapa;
    }

    static List<Integer> nejcastejsi(int[] cetnost) {
        int max = 0;
        for (int c : cetnost) {
            if (c > max) max = c;               // 1. průchod: nejvyšší četnost
        }
        List<Integer> vysledek = new ArrayList<>();
        for (int i = 0; i < cetnost.length; i++) {
            if (max > 0 && cetnost[i] == max) vysledek.add(i);  // 2. průchod: všechny shody
        }
        return vysledek;
    }

    public static void main(String[] args) {
        int[] cetnost = cetnostSouctu(new int[] { 10, 7, 11, 10, 3, 11, 14, 9 });
        for (int s = 3; s <= 18; s++) {
            if (cetnost[s] > 0) System.out.print(s + ":" + cetnost[s] + "x  ");
        }
        System.out.println();
        System.out.println("nejčastěji: " + nejcastejsi(cetnost));
        System.out.println(cetnostZnaku("Oko o oku"));
    }
}
