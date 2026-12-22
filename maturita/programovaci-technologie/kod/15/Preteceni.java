public class Preteceni {
    public static void main(String[] args) {
        int max = Integer.MAX_VALUE;            // 2147483647
        System.out.println(max + 1);
        System.out.println(50_000 * 50_000);
        System.out.println(50_000L * 50_000);

        long spatne = 50_000 * 50_000;          // přeteče ještě před uložením
        System.out.println(spatne);

        byte b = 127;
        b++;
        System.out.println(b);
        try {
            Math.addExact(max, 1);
        } catch (ArithmeticException e) {
            System.out.println("výjimka: " + e.getMessage());
        }
    }
}
