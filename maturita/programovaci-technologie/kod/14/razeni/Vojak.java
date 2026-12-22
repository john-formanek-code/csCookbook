import java.util.Arrays;

public class Vojak implements Comparable<Vojak> {
    private String jmeno;
    private int sila;

    public Vojak(String jmeno, int sila) {
        this.jmeno = jmeno;
        this.sila = sila;
    }

    @Override
    public int compareTo(Vojak druhy) {
        return Integer.compare(sila, druhy.sila);
    }

    @Override
    public String toString() {
        return jmeno + " " + sila;
    }

    public static void main(String[] args) {
        Vojak[] rada = { new Vojak("Švejk", 10), new Vojak("Katz", 30),
                         new Vojak("Lukáš", 15) };
        Arrays.sort(rada);
        System.out.println(Arrays.toString(rada));
    }
}
