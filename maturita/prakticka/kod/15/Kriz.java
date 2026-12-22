public class Kriz {
    static int[] k = new int[3];
    static int testu = 0;

    static void zkousej(int pozice, int max) {
        if (pozice == k.length) {
            System.out.println(k[0] + " " + k[1] + " " + k[2]);
            return;
        }
        for (int cislo = 1; cislo <= max; cislo++) {
            k[pozice] = cislo;                       // zkus
            if (vyhovuje(pozice)) {
                zkousej(pozice + 1, max);            // pokračuj dál
            }
        }                                            // došly možnosti: návrat
    }

    static boolean vyhovuje(int pozice) {
        testu++;
        switch (pozice) {
            case 1:  return k[0] + k[1] == 5;
            case 2:  return k[0] > k[2];
            default: return true;                    // první číslo zatím nic neporušuje
        }
    }

    public static void main(String[] args) {
        zkousej(0, 4);
        System.out.println("testů: " + testu);
    }
}
