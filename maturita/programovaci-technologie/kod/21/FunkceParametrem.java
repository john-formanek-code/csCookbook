import java.util.function.DoubleUnaryOperator;

public class FunkceParametrem {
    static double koren(DoubleUnaryOperator f, double a, double b) {
        while (b - a > 0.0001) {
            double s = (a + b) / 2;
            if (f.applyAsDouble(a) * f.applyAsDouble(s) <= 0) b = s;
            else a = s;
        }
        return (a + b) / 2;
    }

    public static void main(String[] args) {
        System.out.println(Math.round(koren(x -> x * x - 2, 1, 2) * 10_000) / 10_000.0);
        System.out.println(Math.round(koren(x -> Math.cos(x) - x, 0, 1) * 10_000) / 10_000.0);
    }
}
