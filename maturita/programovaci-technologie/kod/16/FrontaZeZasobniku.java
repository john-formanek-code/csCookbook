import java.util.ArrayDeque;
import java.util.Deque;

public class FrontaZeZasobniku {
    private final Deque<Integer> prichod = new ArrayDeque<>();
    private final Deque<Integer> odchod = new ArrayDeque<>();

    void add(int x) {
        prichod.push(x);
    }

    int remove() {
        if (odchod.isEmpty()) {
            while (!prichod.isEmpty()) odchod.push(prichod.pop());  // obrátí pořadí
        }
        return odchod.pop();
    }

    public static void main(String[] args) {
        FrontaZeZasobniku f = new FrontaZeZasobniku();
        f.add(1); f.add(2); f.add(3);
        System.out.print(f.remove() + " ");
        f.add(4);
        System.out.println(f.remove() + " " + f.remove() + " " + f.remove());
    }
}
