public class Prevody {
    public static void main(String[] args) {
        double d = 5;                       // sám: int -> double
        int usek = (int) 3.99;              // ručně, usekne se
        long zaokr = Math.round(3.99);
        byte b = (byte) 200;                // zůstane jen dolních 8 bitů
        System.out.println(d + " " + usek + " " + zaokr + " " + b);

        System.out.println('A' + 1);
        System.out.println((char) ('A' + 1));
        System.out.println('7' - '0');

        System.out.println(0.1 + 0.2);
        System.out.println(0.1 + 0.2 == 0.3);
        System.out.println(Math.abs(0.1 + 0.2 - 0.3) < 0.000001);

        System.out.println(1 + 2 + "a" + 1 + 2);
    }
}
