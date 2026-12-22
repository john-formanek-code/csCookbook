import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Mnozina {
    public static void main(String[] args) {
        List<Integer> cisla = Arrays.asList(5, 3, 5, 9, 3, 1);

        System.out.println(new LinkedHashSet<>(cisla));     // bez duplicit, pořadí vložení
        System.out.println(new TreeSet<>(cisla));           // bez duplicit, seřazené

        Set<Integer> videno = new LinkedHashSet<>();
        for (int x : cisla) {
            if (!videno.add(x)) System.out.print(x + " ");  // add vrátí false = už tam je
        }
        System.out.println("se opakuje");
    }
}
