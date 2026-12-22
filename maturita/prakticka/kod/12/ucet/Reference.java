public class Reference {
    public static void main(String[] args) {
        Ucet a = new Ucet(100);
        Ucet b = a;
        Ucet c = new Ucet(100);
        b.vloz(50);
        System.out.println(a.getZustatek() + " " + c.getZustatek());
        System.out.println((a == b) + " " + (a == c));
        a = c;
        a.vloz(1);
        System.out.println(b.getZustatek() + " " + c.getZustatek());
        b = null;
        System.out.println(b);
    }
}
