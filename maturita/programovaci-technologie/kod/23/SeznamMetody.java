import java.util.ArrayList;
import java.util.List;

public class SeznamMetody {
    public static void main(String[] args) {
        List<String> mesta = new ArrayList<>();
        mesta.add("Praha");
        mesta.add("Brno");
        mesta.add("Jihlava");
        mesta.add(1, "Telč");           // vloží na index 1, ostatní posune
        mesta.set(0, "Plzeň");          // přepíše prvek
        mesta.remove("Brno");
        System.out.println(mesta + " " + mesta.size());
        System.out.println(mesta.get(1) + " " + mesta.indexOf("Jihlava")
                + " " + mesta.contains("Praha") + " " + mesta.indexOf("Praha"));
    }
}
