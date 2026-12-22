import java.util.*;

public class Porovnani {
    public static void main(String[] args) {
        String[] slova = { "pes", "kocka", "mys", "pes", "had" };
        Map<String, Integer> hash = new HashMap<>();
        Map<String, Integer> vlozeni = new LinkedHashMap<>();
        Map<String, Integer> strom = new TreeMap<>();
        for (String s : slova) {
            hash.put(s, s.length());
            vlozeni.put(s, s.length());
            strom.put(s, s.length());
        }
        System.out.println("HashMap        " + hash.keySet());
        System.out.println("LinkedHashMap  " + vlozeni.keySet());
        System.out.println("TreeMap        " + strom.keySet());
        System.out.println("HashSet        " + new HashSet<>(Arrays.asList(slova)).size());
    }
}
