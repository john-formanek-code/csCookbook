import java.util.ArrayDeque;
import java.util.Deque;

public class Zavorky {
    static boolean jsouSpravne(String text) {
        Deque<Character> zasobnik = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                zasobnik.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (zasobnik.isEmpty()) return false;       // není co zavřít
                char o = zasobnik.pop();
                boolean par = (o == '(' && c == ')') || (o == '[' && c == ']')
                           || (o == '{' && c == '}');
                if (!par) return false;                     // zavírá se jiný typ
            }
        }
        return zasobnik.isEmpty();                          // žádná nesmí zbýt otevřená
    }

    public static void main(String[] args) {
        for (String t : new String[] { "{[a+b]*(c)}", "(]", "(()", ")(", "(({{)}}))", "" }) {
            System.out.println("\"" + t + "\" -> " + jsouSpravne(t));
        }
    }
}
