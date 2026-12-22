public class Odkazy {
    public static void main(String[] args) {
        Vojak a = new Vojak("Švejk", 10, 5, 20);
        Vojak b = a;
        Vojak c = new Vojak("Švejk", 10, 5, 20);
        b.lec(10);
        System.out.println(a.getZivoty() + " " + c.getZivoty());
        System.out.println((a == b) + " " + (a == c));
        a = c;
        b = null;
        System.out.println(a.getZivoty() + " " + b);
    }
}
