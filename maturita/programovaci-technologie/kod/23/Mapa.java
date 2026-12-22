import java.util.HashMap;
import java.util.Map;

public class Mapa {
    public static void main(String[] args) {
        Map<String, Integer> linky = new HashMap<>();
        linky.put("Eva", 101);
        linky.put("Jan", 102);
        System.out.println(linky.put("Eva", 205));      // vrátí starou hodnotu
        System.out.println(linky.get("Eva") + " " + linky.get("Ota"));
        System.out.println(linky.getOrDefault("Ota", 0));
        System.out.println(linky.containsKey("Jan") + " " + linky.size());
        System.out.println(linky.remove("Jan") + " " + linky);
    }
}
