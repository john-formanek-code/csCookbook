public class BinarniStrom {
    private static class Uzel {
        int value;
        Uzel levy, pravy;
        Uzel(int value) { this.value = value; }
    }

    private Uzel koren;

    public void vloz(int value) {
        if (koren == null) {
            koren = new Uzel(value);
            return;
        }
        Uzel u = koren;
        while (value != u.value) {              // stejná hodnota se podruhé nevkládá
            if (value < u.value) {
                if (u.levy == null) { u.levy = new Uzel(value); return; }
                u = u.levy;
            } else {
                if (u.pravy == null) { u.pravy = new Uzel(value); return; }
                u = u.pravy;
            }
        }
    }

    public boolean obsahuje(int value) {
        Uzel u = koren;
        while (u != null && u.value != value) {
            u = value < u.value ? u.levy : u.pravy;
        }
        return u != null;
    }

    private void vypis(Uzel u) {
        if (u == null) return;
        vypis(u.levy);                          // 1. všechno menší
        System.out.print(u.value + " ");        // 2. uzel sám
        vypis(u.pravy);                         // 3. všechno větší
    }

    public static void main(String[] args) {
        BinarniStrom s = new BinarniStrom();
        for (int x : new int[] { 50, 30, 70, 20, 40, 60 }) s.vloz(x);
        s.vypis(s.koren);
        System.out.println("| " + s.obsahuje(40) + " " + s.obsahuje(65));
    }
}
