import java.util.Arrays;

public class Quick {
    static void quickSort(int[] data, int leftIndex, int rightIndex) {
        if ((rightIndex - leftIndex) <= 0) {
            return;                             // nejvýš jeden prvek: hotovo
        }
        int i = leftIndex, j = rightIndex;
        int pivot = data[(leftIndex + rightIndex) / 2];
        do {
            while (data[i] < pivot) i++;        // stojí na prvku, který patří doprava
            while (data[j] > pivot) j--;        // stojí na prvku, který patří doleva
            if (i <= j) {
                int pom = data[i];
                data[i] = data[j];
                data[j] = pom;
                i++;
                j--;
            }
        } while (i < j);

        quickSort(data, leftIndex, j);
        quickSort(data, i, rightIndex);
    }

    public static void main(String[] args) {
        int[] pole = { 3, 7, 4, 10, 6, 9, 1, 8, 5, 2 };
        quickSort(pole, 0, pole.length - 1);
        System.out.println(Arrays.toString(pole));
    }
}
