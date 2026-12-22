public class Obdelnik extends Tvar {
    private double a;
    private double b;

    public Obdelnik(double a, double b) {
        super("obdélník");
        this.a = a;
        this.b = b;
    }

    @Override
    public double obsah() {
        return a * b;
    }
}
