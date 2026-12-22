public class Putovani {
    static void a() {
        System.out.println("a začíná");
        try {
            b();
            System.out.println("a po volání b");        // přeskočí se
        } catch (ArithmeticException e) {
            System.out.println("a zachytila: " + e.getMessage());
        }
        System.out.println("a končí normálně");
    }

    static void b() {
        System.out.println("b začíná");
        try {
            c(0);
            System.out.println("b po volání c");        // přeskočí se
        } finally {
            System.out.println("b uklízí");
        }
        System.out.println("b končí");                  // přeskočí se
    }

    static void c(int delitel) {
        System.out.println("c začíná");
        int x = 10 / delitel;                           // tady výjimka vznikne
        System.out.println("c končí, x = " + x);        // přeskočí se
    }

    public static void main(String[] args) {
        a();
        System.out.println("main pokračuje");
    }
}
