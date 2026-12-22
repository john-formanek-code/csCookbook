public class TretiNejvetsi {
    static int kteNejvetsi(int[] data, int k) {
        for (int i = 0; i < k; i++) {                   // jen k průchodů, ne celé řazení
            int posledni = data.length - 1 - i;
            int max = posledni;
            for (int j = 0; j < posledni; j++) {
                if (data[j] > data[max]) max = j;
            }
            int pom = data[posledni];
            data[posledni] = data[max];
            data[max] = pom;
        }
        return data[data.length - k];
    }

    public static void main(String[] args) {
        int[] pole = { 3, 7, 4, 10, 9, 6, 1, 8, 5, 2 };
        System.out.println(kteNejvetsi(pole, 3));
        System.out.println(kteNejvetsi(new int[] { 5, 9, 9, 2 }, 3));
    }
}
