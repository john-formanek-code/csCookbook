public class CoVypise {
    static void hledani() {
        int[] data = { 4, 8, 6, 8, 1 };
        boolean vysledek = false;
        int i = 0;
        while ((vysledek == false) && (i < data.length)) {
            if (data[i] == 8) vysledek = true;
            i++;
        }
        System.out.println(vysledek + " " + i);
    }

    // prohozené větve: takhle vypadala chyba ve vlastním cvičení
    static boolean spatne(int[] data, int hledane) {
        int left = 0;
        int right = data.length - 1;
        while (left <= right) {
            int middle = (left + right) / 2;
            if (data[middle] == hledane) return true;
            if (data[middle] < hledane) {
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        hledani();
        int[] data = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        for (int x : data) {
            if (spatne(data, x)) System.out.println("chybná verze najde jen " + x);
        }
    }
}
