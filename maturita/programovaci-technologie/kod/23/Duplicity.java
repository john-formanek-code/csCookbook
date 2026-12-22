import java.util.HashSet;
import java.util.Set;

public class Duplicity {
    static boolean opakujeSe(int[] pole) {
        Set<Integer> videl = new HashSet<>();
        for (int x : pole) {
            if (!videl.add(x)) return true;     // add vrátí false, když už tam je
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(opakujeSe(new int[] { 7, 3, 9, 3, 1 }));
        System.out.println(opakujeSe(new int[] { 7, 3, 9 }));
    }
}
