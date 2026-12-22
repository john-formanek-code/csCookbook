import java.util.Scanner;

public class OsetreniVstupu {
    public static void main(String[] args) {
        Scanner cti = new Scanner(System.in);
        int n;
        do {
            System.out.println("Zadej počet (1 až 100):");
            n = cti.nextInt();
        } while (n < 1 || n > 100);
        System.out.println("Přijato: " + n);
    }
}
