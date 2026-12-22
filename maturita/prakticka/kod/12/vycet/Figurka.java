public enum Figurka {
    KRAL('K'), DAMA('D'), VEZ('V'), STRELEC('S'), JEZDEC('J'), PESEC('P');

    private final char znak;            // každá hodnota nese svůj znak

    private Figurka(char znak) {
        this.znak = znak;
    }

    public char getZnak() {
        return znak;
    }

    // text ze souboru -> hodnota výčtu, null = taková figurka není
    public static Figurka zTextu(String text) {
        for (Figurka f : Figurka.values()) {
            if (f.name().equalsIgnoreCase(text.trim())) {
                return f;
            }
        }
        return null;
    }
}
