import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ZmenenyKlic {
    public static void main(String[] args) {
        List<String> klic = new ArrayList<>();
        klic.add("Jan");
        Map<List<String>, Integer> mapa = new HashMap<>();
        mapa.put(klic, 1);
        System.out.println(mapa.get(klic));

        klic.add("Eva");                    // změní se obsah, a tím i hashCode
        System.out.println(mapa.get(klic) + " " + mapa.size());
    }
}
