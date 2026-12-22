import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SerazenaMapa {
    static List<Map.Entry<String, Integer>> odNejcastejsiho(Map<String, Integer> pocty) {
        List<Map.Entry<String, Integer>> polozky = new ArrayList<>(pocty.entrySet());
        polozky.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue();         // víc výskytů dřív
            }
            return a.getKey().compareTo(b.getKey());        // při shodě podle abecedy
        });
        return polozky;
    }

    public static void main(String[] args) {
        Map<String, Integer> pocty = new HashMap<>();
        pocty.put("mys", 1);
        pocty.put("a", 3);
        pocty.put("pes", 2);
        pocty.put("kocka", 1);
        for (Map.Entry<String, Integer> e : odNejcastejsiho(pocty)) {
            System.out.println(e.getKey() + ";" + e.getValue());
        }
    }
}
