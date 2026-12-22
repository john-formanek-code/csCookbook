public record ZaznamTeploty(String mesto, double teplota) {
    public static void main(String[] args) {
        ZaznamTeploty a = new ZaznamTeploty("Praha", 12.5);
        ZaznamTeploty b = new ZaznamTeploty("Praha", 12.5);
        System.out.println(a);
        System.out.println(a.mesto() + " " + a.equals(b));
    }
}
