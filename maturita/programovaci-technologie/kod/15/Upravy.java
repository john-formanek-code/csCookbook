public class Upravy {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("abc");
        sb.append(1).append('d');           // na konec
        sb.insert(0, "x");                  // na index 0
        sb.setCharAt(1, 'A');               // přepíše znak
        sb.deleteCharAt(sb.length() - 1);   // smaže poslední
        System.out.println(sb);
        System.out.println(sb.reverse());
        String hotovo = sb.toString();
        System.out.println(hotovo.length());

        StringBuilder a = new StringBuilder("ahoj");
        StringBuilder b = new StringBuilder("ahoj");
        System.out.println(a.equals(b) + " " + a.toString().equals(b.toString()));
    }
}
