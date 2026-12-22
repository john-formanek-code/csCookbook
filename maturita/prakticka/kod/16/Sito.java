public class Sito {
    static boolean[] sito(int n) {
        boolean[] slozene = new boolean[n + 1];     // false = zatím neškrtnuté
        for (int i = 2; i * i <= n; i++) {
            if (slozene[i]) continue;               // složené: násobky už jsou škrtnuté
            for (int j = i * i; j <= n; j += i) {
                slozene[j] = true;
            }
        }
        return slozene;
    }

    public static void main(String[] args) {
        boolean[] slozene = sito(50);
        for (int i = 2; i < slozene.length; i++) {
            if (!slozene[i]) System.out.print(i + " ");
        }
        System.out.println();
    }
}
