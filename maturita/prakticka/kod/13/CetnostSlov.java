import java.util.HashMap;
import java.util.Map;

public class CetnostSlov {
    static Map<String, Integer> spocitej(String[] slova) {
        Map<String, Integer> pocty = new HashMap<>();
        for (String s : slova) {
            pocty.put(s, pocty.getOrDefault(s, 0) + 1);
        }
        return pocty;
    }

    static String nejcastejsi(Map<String, Integer> pocty) {
        String nej = null;
        int max = 0;
        for (Map.Entry<String, Integer> e : pocty.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                nej = e.getKey();
            }
        }
        return nej;
    }

    public static void main(String[] args) {
        String[] slova = "pes a kocka a pes a mys".split(" ");
        Map<String, Integer> pocty = spocitej(slova);
        System.out.println(pocty.get("a") + " " + pocty.get("pes") + " " + pocty.get("slon"));
        System.out.println(nejcastejsi(pocty));
        System.out.println(new java.util.TreeMap<>(pocty));
    }
}
