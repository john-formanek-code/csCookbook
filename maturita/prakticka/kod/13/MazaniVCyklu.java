import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class MazaniVCyklu {
    static List<Integer> data() {
        return new ArrayList<>(Arrays.asList(4, 6, 7, 8, 8, 5));
    }

    public static void main(String[] args) {
        List<Integer> a = data();
        for (int i = 0; i < a.size(); i++) {            // špatně: přeskakuje
            if (a.get(i) % 2 == 0) a.remove(i);
        }
        System.out.println("odpředu:  " + a);

        List<Integer> b = data();
        try {
            for (Integer x : b) {                       // špatně: výjimka
                if (x % 2 == 0) b.remove(x);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("for-each: " + e.getClass().getSimpleName());
        }

        List<Integer> c = data();
        for (int i = c.size() - 1; i >= 0; i--) {       // správně: odzadu
            if (c.get(i) % 2 == 0) c.remove(i);
        }
        System.out.println("odzadu:   " + c);

        List<Integer> d = data();
        Iterator<Integer> it = d.iterator();
        while (it.hasNext()) {                          // správně: iterátor
            if (it.next() % 2 == 0) it.remove();
        }
        System.out.println("iterátor: " + d);

        List<Integer> e = data();
        e.removeIf(x -> x % 2 == 0);                    // správně: na jeden řádek
        System.out.println("removeIf: " + e);
    }
}
