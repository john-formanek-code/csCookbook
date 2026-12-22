public class Zdroje {
    static class Zdroj implements AutoCloseable {
        private final String jmeno;

        Zdroj(String jmeno) {
            this.jmeno = jmeno;
            System.out.println("otevírám " + jmeno);
        }

        public void close() {
            System.out.println("zavírám " + jmeno);
        }
    }

    public static void main(String[] args) {
        try (Zdroj vstup = new Zdroj("vstup");
             Zdroj vystup = new Zdroj("výstup")) {
            System.out.println("pracuji");
            throw new IllegalStateException("porucha");
        } catch (IllegalStateException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally");
        }
    }
}
