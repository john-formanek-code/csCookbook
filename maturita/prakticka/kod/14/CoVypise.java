import java.util.Arrays;

public class CoVypise {
    static void hledani() {
        int[] data = { 4, 8, 6, 8, 1 };
        boolean nalezeno = false;
        int i = 0;
        while (!nalezeno && i < data.length) {
            if (data[i] == 8) nalezeno = true;
            i++;
        }
        System.out.println(nalezeno + " " + i);
    }

    static void pruchod() {
        int[] data = { 6, 2, 9, 4, 3 };
        for (int j = 0; j < data.length - 1; j++) {
            if (data[j] > data[j + 1]) {
                int pom = data[j];
                data[j] = data[j + 1];
                data[j + 1] = pom;
            }
        }
        System.out.println(Arrays.toString(data));
    }

    static void vkladani() {
        int[] data = { 2, 5, 7, 4, 1 };
        int key = data[3];
        int j = 2;
        while (j >= 0 && data[j] > key) {
            data[j + 1] = data[j];
            j--;
        }
        System.out.println(Arrays.toString(data) + " j = " + j);
        data[j + 1] = key;
        System.out.println(Arrays.toString(data));
    }

    static void rozdeleni() {
        int[] data = { 8, 1, 6, 5, 9, 2, 7 };
        int i = 0, j = 6, pivot = data[3];
        do {
            while (data[i] < pivot) i++;
            while (data[j] > pivot) j--;
            if (i <= j) {
                int pom = data[i];
                data[i] = data[j];
                data[j] = pom;
                i++;
                j--;
            }
        } while (i < j);
        System.out.println(Arrays.toString(data) + " i = " + i + ", j = " + j);
    }

    static void bezPomocne() {
        int[] data = { 9, 4 };
        data[0] = data[1];
        data[1] = data[0];
        System.out.println(Arrays.toString(data));
    }

    public static void main(String[] args) {
        hledani();
        pruchod();
        vkladani();
        rozdeleni();
        bezPomocne();
    }
}
