import java.util.Arrays;

public class Cetnosti {
    public static void main(String[] args) {
        int[] hody = { 3, 6, 3, 1, 6, 3 };
        int[] pocet = new int[7];           // index = počet ok, místo 0 se nepoužije
        for (int hod : hody) {
            pocet[hod]++;
        }
        System.out.println(Arrays.toString(pocet));

        int iMax = 0;
        for (int i = 1; i < pocet.length; i++) {
            if (pocet[i] > pocet[iMax]) iMax = i;
        }
        System.out.println("nejčastěji padla " + iMax + ", a to " + pocet[iMax] + "krát");
    }
}
