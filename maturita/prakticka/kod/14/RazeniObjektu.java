import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RazeniObjektu {
    static void insertSort(Kniha[] data) {
        for (int i = 1; i < data.length; i++) {
            Kniha key = data[i];
            int j = i - 1;
            while (j >= 0 && data[j].compareTo(key) > 0) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }

    static void selectSort(Kniha[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < data.length; j++) {
                if (data[j].compareTo(data[min]) < 0) min = j;
            }
            Kniha pom = data[min];
            data[min] = data[i];
            data[i] = pom;
        }
    }

    public static void main(String[] args) {
        Kniha[] knihy = { new Kniha("Kytice", 200), new Kniha("Babička", 200),
                          new Kniha("Válka s mloky", 150), new Kniha("Saturnin", 300) };

        Kniha[] a = knihy.clone(), b = knihy.clone();
        insertSort(a);
        selectSort(b);
        System.out.println("insert: " + Arrays.toString(a));
        System.out.println("select: " + Arrays.toString(b));

        List<Kniha> seznam = new ArrayList<>(Arrays.asList(knihy));
        Collections.sort(seznam);                                   // podle compareTo
        System.out.println("sort:   " + seznam);

        seznam.sort(Comparator.comparing(Kniha::getNazev));         // jiné kritérium
        System.out.println("název:  " + seznam);

        seznam.sort(Comparator.comparingInt(Kniha::getCena).reversed()
                .thenComparing(Kniha::getNazev));                   // cena sestupně, pak název
        System.out.println("cena:   " + seznam);
    }
}
