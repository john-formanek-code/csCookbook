public class Volani {
    static void callSelfEnd(int count) {
        System.out.println("IN count: " + count);
        if (count < 2) {
            callSelfEnd(++count);
        }
        System.out.println("OUT count: " + count);
    }

    public static void main(String[] args) {
        callSelfEnd(0);
    }
}
