import java.text.Collator;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

public class CeskeRazeni {
    public static void main(String[] args) {
        Set<String> podleKodu = new TreeSet<>(Arrays.asList("Zlín", "Čáslav", "Brno"));
        System.out.println(podleKodu);

        Set<String> cesky = new TreeSet<>(Collator.getInstance(new Locale("cs", "CZ")));
        cesky.addAll(podleKodu);
        System.out.println(cesky);
    }
}
