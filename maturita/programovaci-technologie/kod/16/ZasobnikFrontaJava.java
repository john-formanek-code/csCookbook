import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class ZasobnikFrontaJava {
    public static void main(String[] args) {
        Deque<String> zasobnik = new ArrayDeque<>();
        zasobnik.push("A");
        zasobnik.push("B");
        zasobnik.push("C");
        System.out.println(zasobnik.pop() + " " + zasobnik.peek() + " " + zasobnik.size());

        Queue<String> fronta = new ArrayDeque<>();
        fronta.add("A");
        fronta.add("B");
        fronta.add("C");
        System.out.println(fronta.remove() + " " + fronta.peek() + " " + fronta.size());

        fronta.clear();
        System.out.println(fronta.poll());          // prázdná: null
        try {
            fronta.remove();                        // prázdná: výjimka
        } catch (java.util.NoSuchElementException e) {
            System.out.println("NoSuchElementException");
        }
    }
}
