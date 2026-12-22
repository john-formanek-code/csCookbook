import java.util.Scanner;

public class NactiCislo {
    static int nactiVek(Scanner sc) {
        while (true) {
            System.out.println("Zadej věk:");
            String text = sc.nextLine();
            try {
                int vek = Integer.parseInt(text.trim());
                if (vek >= 0) return vek;
                System.out.println("Věk nemůže být záporný.");
            } catch (NumberFormatException e) {
                System.out.println("\"" + text + "\" není celé číslo.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Věk je " + nactiVek(new Scanner(System.in)));
    }
}
