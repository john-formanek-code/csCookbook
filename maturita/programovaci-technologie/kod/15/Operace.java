public enum Operace {
    PLUS("+")  { int spocitej(int a, int b) { return a + b; } },
    KRAT("*")  { int spocitej(int a, int b) { return a * b; } };

    final String znak;

    Operace(String znak) { this.znak = znak; }

    abstract int spocitej(int a, int b);    // každá hodnota ji musí mít

    public static void main(String[] args) {
        for (Operace o : values()) {
            System.out.println("6 " + o.znak + " 7 = " + o.spocitej(6, 7));
        }
    }
}
