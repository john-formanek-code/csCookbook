import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Prevody {
    public static void main(String[] args) {
        String[] pole = { "Praha", "Brno" };

        List<String> pevny = Arrays.asList(pole);               // pohled na pole
        try {
            pevny.add("Telč");
        } catch (UnsupportedOperationException e) {
            System.out.println("nejde přidat");
        }

        List<String> seznam = new ArrayList<>(Arrays.asList(pole));     // skutečná kopie
        seznam.add("Telč");
        String[] zpet = seznam.toArray(new String[0]);
        System.out.println(seznam.size() + " " + zpet.length + " " + pole.length);

        int[] cisla = { 3, 1, 2 };
        List<Integer> seznamCisel = new ArrayList<>();
        for (int c : cisla) seznamCisel.add(c);                 // int[] se převádí cyklem
        System.out.println(seznamCisel);
    }
}
