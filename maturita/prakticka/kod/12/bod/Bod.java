public class Bod {
    // atributy
    private double x;
    private double y;

    // konstruktor
    public Bod(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // vzdálenost od počátku souřadnic (Pythagorova věta)
    public double vzdalenost() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public String toString() {
        return "[" + x + "; " + y + "]";
    }
}
