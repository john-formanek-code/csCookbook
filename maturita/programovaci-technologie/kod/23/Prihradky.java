public class Prihradky {
    static int prihradka(Object klic, int delka) {
        int h = klic.hashCode();
        h = h ^ (h >>> 16);                 // přimíchá horní polovinu bitů
        return h & (delka - 1);             // pro 16 zbytek po dělení, nikdy záporný
    }

    public static void main(String[] args) {
        String[] klice = { "Eva", "Petr", "Jan", "Karel", "Ota" };
        System.out.println("klíč    hashCode  z 16  z 32");
        for (String k : klice) {
            System.out.printf("%-6s %9d %5d %5d%n", k, k.hashCode(),
                    prihradka(k, 16), prihradka(k, 32));
        }
    }
}
