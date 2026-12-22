public class Nemennost {
    public static void main(String[] args) {
        String a = "ahoj";
        String b = a;                       // druhý odkaz na tentýž text
        a.toUpperCase();                    // výsledek se zahodí
        System.out.println(a);
        a = a.toUpperCase();                // odkaz a míří na nový text
        System.out.println(a + " " + b);

        StringBuilder x = new StringBuilder("ahoj");
        StringBuilder y = x;                // druhý odkaz na tentýž objekt
        x.append("!");                      // mění se přímo objekt
        System.out.println(x + " " + y);
    }
}
