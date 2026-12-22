import java.util.ArrayDeque;
import java.util.Deque;

public class SoucetZasobnikem {
    static int secti(Deque<Integer> zasobnik) {
        while (zasobnik.size() > 1) {           // musí zbýt aspoň dvě čísla
            int a = zasobnik.pop();
            int b = zasobnik.pop();
            zasobnik.push(a + b);
        }
        return zasobnik.pop();                  // poslední číslo je součet
    }

    public static void main(String[] args) {
        Deque<Integer> zasobnik = new ArrayDeque<>();
        for (int x : new int[] { 12, -4, 7, 20, -9 }) zasobnik.push(x);
        System.out.println(secti(zasobnik));
    }
}
