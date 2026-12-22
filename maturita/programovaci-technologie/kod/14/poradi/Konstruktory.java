class Vojak {
    Vojak() {
        System.out.println("voják");
    }
}

class Strelec extends Vojak {
    Strelec() {
        System.out.println("střelec");      // super() doplní překladač
    }
}

class Ostrelovac extends Strelec {
    Ostrelovac(String jmeno) {
        System.out.println("ostřelovač " + jmeno);
    }
}

public class Konstruktory {
    public static void main(String[] args) {
        new Ostrelovac("Katz");
    }
}
