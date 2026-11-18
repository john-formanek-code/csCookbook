
public class Newton {

    static final double EPSILON = 0.000001;

    static double f(double x) { return x*x-2; }
    static double df(double x) { return 2*x; }

    static double newton(double x0) {

        while (Math.abs(x0) >= EPSILON) {

        }

        return x0;
    }

    public static void main(String[] args) {
        System.out.println(newton(8));
    }
}
