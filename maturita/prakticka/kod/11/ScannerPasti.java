import java.util.Scanner;

public class ScannerPasti {
    public static void main(String[] args) {
        Scanner sc = new Scanner("3\nHradec Králové\n");
        int pocet = sc.nextInt();
        String mesto = sc.nextLine();
        System.out.println(pocet + " [" + mesto + "]");
        System.out.println("[" + sc.nextLine() + "]");

        Scanner carky = new Scanner("1,2\n3,4").useDelimiter(",");
        while (carky.hasNext()) {
            System.out.print("[" + carky.next().replace("\n", "\\n") + "] ");
        }
        System.out.println();
    }
}
