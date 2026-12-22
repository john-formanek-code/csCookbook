import java.util.Arrays;

public class Razeni {
    static void bubbleSort(int[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - i - 1; j++) {
                if (data[j] > data[j + 1]) {
                    int pom = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = pom;
                }
            }
        }
    }

    static void bubbleSortSortedCheck(int[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            boolean swapped = false;            // v každém průchodu znovu
            for (int j = 0; j < data.length - i - 1; j++) {
                if (data[j] > data[j + 1]) {
                    int pom = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = pom;
                    swapped = true;
                }
            }
            if (!swapped) return;               // žádná výměna = seřazeno
        }
    }

    static void selectSort(int[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            int minValueIndex = i;
            for (int j = i + 1; j < data.length; j++) {
                if (data[j] < data[minValueIndex]) {
                    minValueIndex = j;
                }
            }
            int pom = data[minValueIndex];
            data[minValueIndex] = data[i];
            data[i] = pom;
        }
    }

    static void selectSortMax(int[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            int posledni = data.length - 1 - i;
            int maxPos = posledni;
            for (int j = 0; j < posledni; j++) {
                if (data[j] > data[maxPos]) {
                    maxPos = j;
                }
            }
            int pom = data[posledni];
            data[posledni] = data[maxPos];
            data[maxPos] = pom;
        }
    }

    static void insertSort(int[] data) {
        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;
            while ((j >= 0) && (data[j] > key)) {
                data[j + 1] = data[j];          // posun doprava
                j--;
            }
            data[j + 1] = key;                  // vložení do mezery
        }
    }

    public static void main(String[] args) {
        int[] pole = { 3, 7, 4, 10, 9, 6, 1, 8, 5, 2 };
        int[] a = pole.clone(), b = pole.clone(), c = pole.clone(), d = pole.clone(), e = pole.clone();
        bubbleSort(a);
        bubbleSortSortedCheck(b);
        selectSort(c);
        selectSortMax(d);
        insertSort(e);
        System.out.println(Arrays.toString(a));
        System.out.println("všechny stejné: " + (Arrays.equals(a, b) && Arrays.equals(a, c)
                && Arrays.equals(a, d) && Arrays.equals(a, e)));
    }
}
