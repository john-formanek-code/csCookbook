public class Trojuhelnik extends Tvar {
    private double a;
    private double vyska;

    public Trojuhelnik(double a, double vyska) {
        super("trojúhelník");
        this.a = a;
        this.vyska = vyska;
    }

    @Override
    public double obsah() {
        return a * vyska / 2;
    }
}
