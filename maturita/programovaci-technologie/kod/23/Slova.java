import java.util.HashMap;
import java.util.Map;

public class Slova {
    public static void main(String[] args) {
        String[] slova = "pes a kocka a pes a mys".split(" ");
        Map<String, Integer> pocty = new HashMap<>();
        for (String s : slova) {
            pocty.put(s, pocty.getOrDefault(s, 0) + 1);
        }

        String nej = null;
        for (Map.Entry<String, Integer> e : pocty.entrySet()) {
            if (nej == null || e.getValue() > pocty.get(nej)) {
                nej = e.getKey();
            }
        }
        System.out.println(nej + " " + pocty.get(nej) + ", různých slov " + pocty.size());
    }
}
