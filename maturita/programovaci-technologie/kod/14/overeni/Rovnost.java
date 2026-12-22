import java.util.ArrayList;
import java.util.List;

public class Rovnost {
    static class Vojak {
        String jmeno;
        Vojak(String jmeno) { this.jmeno = jmeno; }
        public boolean equals(Vojak v) { return jmeno.equals(v.jmeno); }
    }
    static class Obdelnik {
        int a, b;
        void setSirka(int x) { a = x; }
        void setVyska(int x) { b = x; }
        int obsah() { return a * b; }
    }
    static class Ctverec extends Obdelnik {
        void setSirka(int x) { a = x; b = x; }
        void setVyska(int x) { a = x; b = x; }
    }
    static class Oddil {
        void pridej(Vojak v) { }
        void pridejVsechny(Vojak[] r) { for (Vojak v : r) pridej(v); }
    }
    static class Pocitany extends Oddil {
        int n = 0;
        void pridej(Vojak v) { n++; super.pridej(v); }
        void pridejVsechny(Vojak[] r) { n += r.length; super.pridejVsechny(r); }
    }
    public static void main(String[] args) {
        Vojak a = new Vojak("Švejk"), b = new Vojak("Švejk");
        List<Vojak> s = new ArrayList<>();
        s.add(a);
        System.out.println(a.equals(b) + " " + s.contains(b));
        Obdelnik o = new Ctverec();
        o.setSirka(5);
        o.setVyska(4);
        System.out.println(o.obsah());
        Pocitany p = new Pocitany();
        p.pridejVsechny(new Vojak[] { a, b });
        System.out.println(p.n);
    }
}
