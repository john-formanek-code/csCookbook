import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Skupiny {
    static Map<String, List<String>> podleTridy(String[] radky) {
        Map<String, List<String>> tridy = new TreeMap<>();
        for (String radek : radky) {
            String[] cast = radek.split(";");       // třída;příjmení
            if (!tridy.containsKey(cast[0])) {
                tridy.put(cast[0], new ArrayList<>());
            }
            tridy.get(cast[0]).add(cast[1]);
        }
        return tridy;
    }

    public static void main(String[] args) {
        String[] radky = { "4B;Malá", "4A;Novák", "4B;Dvořák", "4A;Černá" };
        for (Map.Entry<String, List<String>> e : podleTridy(radky).entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }
}
