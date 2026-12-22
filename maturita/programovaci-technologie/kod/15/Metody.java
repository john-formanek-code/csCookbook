import java.util.Arrays;

public class Metody {
    public static void main(String[] args) {
        String s = "Jan Novák";
        System.out.println(s.length() + " " + s.charAt(4));
        System.out.println(s.indexOf(' ') + " " + s.indexOf('x'));
        System.out.println(s.substring(0, 3) + "|" + s.substring(4));
        System.out.println(s.toUpperCase() + " " + s.replace('a', 'e'));
        System.out.println(s.contains("Nov") + " " + s.startsWith("jan"));
        System.out.println(Arrays.toString("4A;Novák;1".split(";")));
        System.out.println("[" + "  ahoj ".trim() + "] " + "  ".isEmpty() + " " + "  ".isBlank());
        System.out.println(String.join("-", "a", "b", "c"));
        System.out.println("abc".compareTo("abd") + " " + "10".compareTo("9") + " "
                + ("Čech".compareTo("Zdeněk") > 0));
        System.out.println("Ahoj".equalsIgnoreCase("AHOJ"));
    }
}
