import java.util.Arrays;

public class Retezce {
    public static void main(String[] args) {
        String a = "Praha";
        String b = "Praha;5".split(";")[0];     // stejný text, jiný objekt
        System.out.println((a == b) + " " + a.equals(b));

        String s = "  Praha ";
        s.trim();                               // výsledek se zahodil
        System.out.println("[" + s + "]");
        s = s.trim();
        System.out.println("[" + s + "] " + s.length());

        System.out.println(Arrays.toString("a;b;;".split(";")));
        System.out.println(Arrays.toString("a;b;;".split(";", -1)));
        System.out.println(Arrays.toString("1.2.3".split(".")));
        System.out.println(Arrays.toString("1.2.3".split("\\.")));
        System.out.println(Arrays.toString("5   7 9".split(" ")));
        System.out.println(Arrays.toString("5   7 9".split("\\s+")));
        System.out.println("".split(";").length);

        System.out.println("Tower:a8".substring(6) + " " + "Tower:a8".substring(0, 5));
        System.out.println("Tower:a8".indexOf(':') + " " + "Tower:a8".indexOf('x'));
        System.out.println("10".compareTo("9") < 0);
    }
}
