import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class MestaPrumery {
    static Map<String, List<Double>> seskup(List<String> radky) {
        Map<String, List<Double>> mereni = new TreeMap<>();
        for (String radek : radky) {
            String[] cast = radek.split(";");
            double teplota = Double.parseDouble(cast[1].replace(',', '.'));
            if (!mereni.containsKey(cast[0])) {
                mereni.put(cast[0], new ArrayList<>());     // první měření města
            }
            mereni.get(cast[0]).add(teplota);
        }
        return mereni;
    }

    static double prumer(List<Double> hodnoty) {
        double soucet = 0;
        for (double h : hodnoty) soucet += h;
        return soucet / hodnoty.size();
    }

    public static void main(String[] args) {
        List<String> radky = new ArrayList<>();
        radky.add("Praha;4,5");
        radky.add("Dakar;31,0");
        radky.add("Praha;-1,5");
        radky.add("Nagano;2,0");
        radky.add("Dakar;28,0");
        for (Map.Entry<String, List<Double>> e : seskup(radky).entrySet()) {
            System.out.printf(Locale.forLanguageTag("cs"), "%s;%d;%.1f%n",
                    e.getKey(), e.getValue().size(), prumer(e.getValue()));
        }
    }
}
