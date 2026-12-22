public class Fibonacci {
    static long volani = 0;

    static long fib(int n) {
        volani++;
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        for (int n : new int[] { 5, 10, 20, 30 }) {
            volani = 0;
            System.out.println(n + ": " + fib(n) + ", volání " + volani);
        }
    }
}
