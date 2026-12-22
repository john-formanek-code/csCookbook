public class Bisekce {
    static boolean binarySearch(int[] data, int hledane) {
        int left = 0;
        int right = data.length - 1;

        while (left <= right) {                 // interval ještě není prázdný
            int middle = (left + right) / 2;
            if (data[middle] == hledane) {
                return true;
            }
            if (data[middle] > hledane) {
                right = middle - 1;             // hledané je vlevo
            } else {
                left = middle + 1;              // hledané je vpravo
            }
        }
        return false;
    }

    static boolean jeSerazene(int[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1] > data[i]) return false;    // stačí jedna špatná dvojice
        }
        return true;
    }

    static int prvniVyskyt(int[] data, int hledane) {
        int left = 0, right = data.length - 1, nalez = -1;
        while (left <= right) {
            int middle = (left + right) / 2;
            if (data[middle] >= hledane) {
                if (data[middle] == hledane) nalez = middle;
                right = middle - 1;             // i po nálezu hledej dál vlevo
            } else {
                left = middle + 1;
            }
        }
        return nalez;
    }

    public static void main(String[] args) {
        int[] pole = { 2, 5, 8, 12, 16, 23, 38, 56, 72, 91 };
        System.out.println("23: " + binarySearch(pole, 23) + ", 24: " + binarySearch(pole, 24));

        int[] rozhazene = { 11, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        System.out.println("seřazené: " + jeSerazene(pole) + ", " + jeSerazene(rozhazene));
        System.out.println("11 v rozházeném poli: " + binarySearch(rozhazene, 11));

        int[] opakovane = { 1, 4, 4, 4, 4, 7, 9 };
        System.out.println("první čtyřka: " + prvniVyskyt(opakovane, 4));
        System.out.println("prázdné pole: " + binarySearch(new int[0], 5));
    }
}
