import java.util.HashMap;
import java.util.Map;

public class Zaznam {
    record Pole(char sloupec, int radek) { }

    public static void main(String[] args) {
        Map<Pole, String> sachovnice = new HashMap<>();
        sachovnice.put(new Pole('e', 1), "král");
        System.out.println(sachovnice.get(new Pole('e', 1)));
        System.out.println(new Pole('e', 1));
    }
}
