import java.io.*;

/** Ověření tvrzení v kapitole 17. Do textu se nesází. */
public class Overeni17 {
    static int vraci() { try { System.out.print("try "); return 1; } finally { System.out.print("finally "); } }
    @SuppressWarnings("finally") static int spolkne() { try { throw new RuntimeException("x"); } finally { return 2; } }
    static int promenna() { int x = 1; try { return x; } finally { x = 5; } }
    static void vCatch() { try { throw new RuntimeException("první"); } catch (RuntimeException e) { throw new IllegalStateException("druhá"); } finally { System.out.print("finally "); } }
    static void rek(int n) { rek(n + 1); }
    static class A implements AutoCloseable { public void close() throws IOException { throw new IOException("zavření"); } }
    public static void main(String[] args) throws Exception {
        System.out.println(vraci()); System.out.println(spolkne()); System.out.println(promenna());
        try { vCatch(); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { rek(0); } catch (Error e) { System.out.println("zachycen Error: " + e.getClass().getSimpleName()); }
        try { rek(0); } catch (Throwable e) { System.out.println("je Exception? " + (e instanceof Exception)); }
        try (A a = new A()) { throw new IllegalStateException("blok"); } catch (Exception e) { System.out.println(e.getMessage() + ", potlačená: " + e.getSuppressed()[0].getMessage()); }
        A a = new A();
        try { try { throw new IllegalStateException("blok"); } finally { a.close(); } } catch (Exception e) { System.out.println("ruční zavření: " + e.getMessage() + ", potlačených " + e.getSuppressed().length); }
        try { try { Integer.parseInt("x"); } catch (NumberFormatException e) { throw new IOException("řádek 3 je vadný", e); } } catch (IOException e) { System.out.println(e.getMessage() + " <- " + e.getCause()); }
        System.out.println(5.0 / 0 + " " + 0.0 / 0 + " " + (Integer.MAX_VALUE + 1));
        String s = null; int[] p = new int[5];
        Runnable[] r = { () -> s.length(), () -> p[5]++, () -> { Object o = "text"; Integer i = (Integer) o; }, () -> new int[-1].clone(), () -> Integer.parseInt("12,5"), () -> "ahoj".charAt(10), () -> new java.util.ArrayList<String>().get(0), () -> new java.util.Scanner("").next(), () -> new java.util.Scanner("x").nextInt() };
        for (Runnable x : r) try { x.run(); } catch (RuntimeException e) { System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage()); }
        try { new FileReader("neni.txt"); } catch (FileNotFoundException e) { System.out.println(e.getMessage()); }
        System.out.println(new ArithmeticException() instanceof RuntimeException);
    }
}
