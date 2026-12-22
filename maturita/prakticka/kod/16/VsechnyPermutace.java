public class VsechnyPermutace {
    static void permutuj(String hotovo, String zbyva) {
        if (zbyva.isEmpty()) {
            System.out.print(hotovo + " ");
            return;
        }
        for (int i = 0; i < zbyva.length(); i++) {
            permutuj(hotovo + zbyva.charAt(i),
                     zbyva.substring(0, i) + zbyva.substring(i + 1));
        }
    }

    public static void main(String[] args) {
        permutuj("", "ABC");
        System.out.println();
    }
}
