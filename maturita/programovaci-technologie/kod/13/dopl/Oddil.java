import java.util.ArrayList;
import java.util.List;

public class Oddil {
    private List<String> jmena = new ArrayList<>(List.of("Švejk", "Lukáš"));

    public List<String> getJmena() {
        return jmena;                       // vydá skutečný seznam
    }

    public List<String> getKopie() {
        return new ArrayList<>(jmena);
    }

    public static void main(String[] args) {
        Oddil o = new Oddil();
        o.getKopie().clear();
        System.out.println(o.jmena.size());
        o.getJmena().clear();
        System.out.println(o.jmena.size());
    }
}
