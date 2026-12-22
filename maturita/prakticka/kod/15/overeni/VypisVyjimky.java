public class VypisVyjimky {
    static int dil(int celek, int pocet) {
        return celek / pocet;
    }

    public static void main(String[] args) {
        try { dil(10, 0); } catch (ArithmeticException e) {
            System.out.println("Exception in thread \"main\" " + e);
            for (StackTraceElement s : e.getStackTrace()) System.out.println("    at " + s);
        }
    }
}
