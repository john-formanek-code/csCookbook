import java.util.function.DoubleUnaryOperator;

public class FunkceParametrem {
    static double puleni(DoubleUnaryOperator f, double a, double b, double presnost) {
        while (b - a > presnost) {
            double s = (a + b) / 2;
            if (f.applyAsDouble(a) * f.applyAsDouble(s) <= 0) b = s;
            else a = s;
        }
        return (a + b) / 2;
    }

    public static void main(String[] args) {
        System.out.println(puleni(x -> x * x - 2, 1, 2, 1e-9));
        System.out.println(puleni(x -> Math.cos(x) - x, 0, 1, 1e-9));
    }
}
