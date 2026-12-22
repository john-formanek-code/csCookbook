public class Koule {
    private double polomer;

    public Koule(double polomer) {
        this.polomer = polomer <= 0 ? 1 : polomer;    // neplatný nahradí 1
    }

    public double getPolomer() {
        return polomer;
    }

    public double povrch() {
        return 4 * Math.PI * polomer * polomer;
    }
}
