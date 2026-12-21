public class NahodneDatum {
    public static void main(String[] args) {
        int[][] mesice = {
            {1, 31}, {1, 28}, {1, 31}, {1, 30}, {1, 31}, {1, 30}, {1, 31}, {1, 31}, {1, 30}, {1, 31}, {1, 30}, {1, 31}
        };//mesice array

        int randomCislo = (int) (Math.random() * 365) + 1; //int
        int mesic = 1, den = randomCislo;

        for (int i = 0; i < mesice.length; i++) {
            if (den <= mesice[i][1]) {
                mesic = mesice[i][0];
                break;
            }
            den -= mesice[i][1];
        }

        System.out.println(den + "." + mesic + ".2025");
    }
}
