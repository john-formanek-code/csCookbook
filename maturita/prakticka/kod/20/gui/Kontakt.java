package gui;

public class Kontakt {
    private final String jmeno;
    private final String telefon;

    public Kontakt(String jmeno, String telefon) {
        this.jmeno = jmeno;
        this.telefon = telefon;
    }

    public String getJmeno() {
        return jmeno;
    }

    public String getTelefon() {
        return telefon;
    }
}
