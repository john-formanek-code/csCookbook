import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Nejcastejsi {
    public static void main(String[] args) {
        Map<String, Integer> pocty = new HashMap<>();
        for (String s : "pes a kocka a pes a".split(" ")) {
            pocty.put(s, pocty.getOrDefault(s, 0) + 1);
        }

        List<Map.Entry<String, Integer>> dvojice = new ArrayList<>(pocty.entrySet());
        dvojice.sort((a, b) -> b.getValue() - a.getValue());    // sestupně podle počtu
        for (Map.Entry<String, Integer> d : dvojice) {
            System.out.println(d.getKey() + " " + d.getValue());
        }
    }
}
