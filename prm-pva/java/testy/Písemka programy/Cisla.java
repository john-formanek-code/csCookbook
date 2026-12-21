public class Cisla {
    public static void main(String[] args) {
        int size = 10; // Počet řádků

        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
