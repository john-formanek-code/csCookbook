import java.util.ArrayDeque;
import java.util.Queue;

public class BinarniStrom {
    static class Uzel {
        int value;                      // uložená hodnota
        Uzel levy, pravy;               // odkazy na potomky, null = není
        Uzel(int value) { this.value = value; }
    }

    static Uzel vloz(Uzel u, int x) {
        if (u == null) return new Uzel(x);              // volné místo, sem patří
        if (x < u.value) u.levy = vloz(u.levy, x);      // menší vlevo
        if (x > u.value) u.pravy = vloz(u.pravy, x);    // větší vpravo
        return u;                                       // stejná hodnota: nic
    }

    static boolean obsahuje(Uzel u, int x) {
        while (u != null) {
            if (x == u.value) return true;
            u = x < u.value ? u.levy : u.pravy;         // druhá větev odpadá
        }
        return false;                                   // došlo se na prázdné místo
    }

    static void inorder(Uzel u) {
        if (u == null) return;              // prázdný podstrom, konec rekurze
        inorder(u.levy);                    // 1. všechno menší
        System.out.print(u.value + " ");    // 2. uzel sám
        inorder(u.pravy);                   // 3. všechno větší
    }

    static void preorder(Uzel u) {
        if (u == null) return;
        System.out.print(u.value + " ");
        preorder(u.levy);
        preorder(u.pravy);
    }

    static void postorder(Uzel u) {
        if (u == null) return;
        postorder(u.levy);
        postorder(u.pravy);
        System.out.print(u.value + " ");
    }

    static void poPatrech(Uzel koren) {
        Queue<Uzel> fronta = new ArrayDeque<>();
        if (koren != null) fronta.add(koren);
        while (!fronta.isEmpty()) {
            Uzel u = fronta.remove();
            System.out.print(u.value + " ");
            if (u.levy != null) fronta.add(u.levy);
            if (u.pravy != null) fronta.add(u.pravy);
        }
    }

    static int vyska(Uzel u) {
        if (u == null) return -1;                       // list tak vyjde na nulu
        return 1 + Math.max(vyska(u.levy), vyska(u.pravy));
    }

    public static void main(String[] args) {
        Uzel koren = null;
        for (int x : new int[] { 50, 30, 70, 20, 40, 60 }) koren = vloz(koren, x);
        System.out.print("pre-order:  "); preorder(koren);
        System.out.print("\nin-order:   "); inorder(koren);
        System.out.print("\npost-order: "); postorder(koren);
        System.out.print("\npo patrech: "); poPatrech(koren);
        System.out.println("\nvýška " + vyska(koren));
        System.out.println("40: " + obsahuje(koren, 40) + ", 65: " + obsahuje(koren, 65));
    }
}
