public class KopieMatice {
    public static void main(String[] args) {
        int[][] a = { { 1, 2 }, { 3, 4 } };
        int[][] melka = a.clone();                  // zkopíruje jen odkazy na řádky
        int[][] hluboka = new int[a.length][];
        for (int r = 0; r < a.length; r++) {
            hluboka[r] = a[r].clone();              // zkopíruje každý řádek
        }
        a[0][0] = 99;
        System.out.println(melka[0][0] + " " + hluboka[0][0]);
    }
}
