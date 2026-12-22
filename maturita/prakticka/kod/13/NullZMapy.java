import java.util.HashMap;
import java.util.Map;

public class NullZMapy {
    public static void main(String[] args) {
        Map<String, Integer> body = new HashMap<>();
        body.put("Eva", 12);
        System.out.println(body.get("Jan"));
        System.out.println(body.getOrDefault("Jan", 0));
        try {
            int b = body.get("Jan");                // null nejde rozbalit na int
        } catch (NullPointerException e) {
            System.out.println("NullPointerException");
        }
    }
}
