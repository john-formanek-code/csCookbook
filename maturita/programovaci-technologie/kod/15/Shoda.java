public class Shoda {
    public static void main(String[] args) {
        String a = "Praha";
        String b = "Praha";
        String c = new String("Praha");
        String cast = "Pra";
        String d = cast + "ha";             // vznikne až za běhu

        System.out.println((a == b) + " " + a.equals(b));
        System.out.println((a == c) + " " + a.equals(c));
        System.out.println((a == d) + " " + a.equals(d));
        System.out.println(a == d.intern());
        System.out.println(a == "Pra" + "ha");  // spojí už překladač
    }
}
