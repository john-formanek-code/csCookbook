public class Mereni implements Zapisovatelny {
    private String mesto;
    private double teplota;

    public Mereni(String mesto, double teplota) {
        this.mesto = mesto;
        this.teplota = teplota;
    }

    @Override
    public String naRadek() {
        return mesto + ";" + teplota;
    }
}
