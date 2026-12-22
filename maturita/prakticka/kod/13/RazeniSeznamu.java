import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RazeniSeznamu {
    public static void main(String[] args) {
        List<String> mesta = new ArrayList<>();
        Collections.addAll(mesta, "Olomouc", "Brno", "Praha", "Zlín");

        Collections.sort(mesta);                                    // přirozené pořadí
        System.out.println(mesta);
        mesta.sort(Comparator.comparingInt(String::length)          // podle délky,
                .thenComparing(Comparator.reverseOrder()));         // při shodě od Z k A
        System.out.println(mesta);
    }
}
