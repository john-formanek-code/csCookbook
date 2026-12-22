import java.util.ArrayList;
import java.util.List;

public class BezGenerik {
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        List stary = new ArrayList();           // bez typu: vejde se cokoli
        stary.add("Jihlava");
        stary.add(42);
        try {
            String s = (String) stary.get(1);   // chyba až za běhu
            System.out.println(s);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException");
        }

        List<String> novy = new ArrayList<>();
        novy.add("Jihlava");
        // novy.add(42);                        // nepřeloží se
        String s = novy.get(0);                 // bez přetypování
        System.out.println(s);
        System.out.println(novy.getClass() == new ArrayList<Integer>().getClass());
    }
}
