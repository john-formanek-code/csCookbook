public class Trojuhelnik {
    public static void main(String[] args) {
        int[][] t = new int[4][];               // zatím jen 4 prázdné odkazy
        for (int r = 0; r < t.length; r++) {
            t[r] = new int[r + 1];              // každý řádek jinak dlouhý
            for (int s = 0; s < t[r].length; s++) {
                t[r][s] = s + 1;
            }
        }
        for (int[] radek : t) {
            for (int x : radek) System.out.print(x + " ");
            System.out.println();
        }
    }
}
