public class ZkosenyCtverec {
    public static void main(String[] args) {
        int size = 20; // Velikost čtverce

        for (int i = 0; i < size; i++) {
            // Odsazení
            for (int j = 0; j < size - i - 1; j++) {
                System.out.print(" ");
            }
            //hvězdičky
            for (int j = 0; j < size; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
