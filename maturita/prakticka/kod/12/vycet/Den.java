public enum Den {
    PO, UT, ST, CT, PA, SO, NE;

    public boolean jeVikend() {
        return this == SO || this == NE;
    }

    public static void main(String[] args) {
        Den d = Den.CT;
        System.out.println(d + " " + d.ordinal() + " " + d.jeVikend());
        System.out.println(Den.values().length + " " + Den.values()[0]);
        System.out.println(Den.valueOf("SO").jeVikend());
        System.out.println(d == Den.valueOf("CT"));
        System.out.println(d.compareTo(Den.PO));

        switch (d) {
            case SO:
            case NE:
                System.out.println("volno");
                break;
            default:
                System.out.println("škola");
        }
        try {
            Den.valueOf("so");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
