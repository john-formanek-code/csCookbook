import java.util.Locale;

public class Vypis {
    public static void main(String[] args) {
        Locale cs = Locale.forLanguageTag("cs-CZ");
        System.out.println(String.format(cs, "%.2f", 12.206));
        System.out.println(String.format(Locale.US, "%.2f", 12.206));
        System.out.println(String.format("[%5d]", 42));
        System.out.println(String.format("[%-5d]", 42));
        System.out.println(String.format("[%05d]", 42));
        System.out.println(String.format("[%-8s]", "Praha"));
        System.out.println(String.format(cs, "[%8.1f]", -3.25));
        System.out.println(String.format("%d %%", 50));
    }
}
