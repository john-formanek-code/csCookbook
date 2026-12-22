public class TestBod {
    public static void main(String[] args) {
        Bod[] body = { new Bod(3, 4), new Bod(-6, 8), new Bod(1, 1) };

        Bod nejdal = body[0];
        for (Bod b : body) {
            System.out.println(b + " -> " + b.vzdalenost());
            if (b.vzdalenost() > nejdal.vzdalenost()) {
                nejdal = b;             // pamatuju si celý objekt
            }
        }
        System.out.println("Nejdál je " + nejdal);
    }
}
