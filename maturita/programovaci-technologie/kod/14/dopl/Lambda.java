interface Zbran {
    int poskozeni(int sila);
}

class Mec implements Zbran {
    @Override
    public int poskozeni(int sila) {
        return sila + 5;
    }
}

public class Lambda {
    static void uder(int sila, Zbran zbran) {
        System.out.println(zbran.poskozeni(sila));
    }

    public static void main(String[] args) {
        uder(10, new Mec());
        uder(10, sila -> sila + 5);
        uder(10, sila -> sila * 2);
    }
}
