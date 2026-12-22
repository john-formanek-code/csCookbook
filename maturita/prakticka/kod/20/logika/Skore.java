public class Skore {
    static int noveSkore(int skore, int a, int b, int c) {
        if (a == b && b == c) return skore * 3;             // tři stejné
        if (a == b || b == c || a == c) return skore * 2;   // právě dvě stejné
        return skore / 2;                                   // celočíselně
    }

    public static void main(String[] args) {
        int[][] tahy = {{4, 4, 7}, {1, 5, 9}, {3, 3, 3}, {0, 2, 8}, {6, 1, 6}};
        int skore = 10;
        for (int[] t : tahy) {
            int nove = noveSkore(skore, t[0], t[1], t[2]);
            System.out.println(t[0] + " " + t[1] + " " + t[2] + ": " + skore + " -> " + nove);
            skore = nove;
        }
        skore = 10;
        int proher = 0;
        while (skore > 0) {
            skore = noveSkore(skore, 1, 2, 3);
            proher++;
            System.out.print(skore + " ");
        }
        System.out.println("po " + proher + " prohrách");
    }
}
