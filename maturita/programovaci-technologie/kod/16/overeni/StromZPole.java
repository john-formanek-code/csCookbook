public class StromZPole {
    static class Uzel {
        int value;
        Uzel levy, pravy;
        Uzel(int value) { this.value = value; }
    }

    static Uzel postav(int[] pole, int od, int po) {
        if (od > po) return null;                       // prázdný úsek
        int stred = (od + po) / 2;
        Uzel u = new Uzel(pole[stred]);                 // prostřední je kořen
        u.levy = postav(pole, od, stred - 1);           // levá půlka
        u.pravy = postav(pole, stred + 1, po);          // pravá půlka
        return u;
    }

    static void preorder(Uzel u) {
        if (u == null) return;
        System.out.print(u.value + " ");
        preorder(u.levy);
        preorder(u.pravy);
    }

    public static void main(String[] args) {
        int[] pole = { 20, 30, 40, 50, 60, 70, 80 };
        preorder(postav(pole, 0, pole.length - 1));
        System.out.println();
    }
}
