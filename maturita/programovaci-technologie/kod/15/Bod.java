public class Bod {
    private int x;
    private int y;

    public Bod(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "[" + x + ", " + y + "]";
    }

    static class BezTextu { }

    public static void main(String[] args) {
        Bod b = new Bod(3, 4);
        System.out.println(b);              // zavolá toString sama
        System.out.println("bod " + b);

        String zdedeny = new BezTextu().toString();
        System.out.println(zdedeny.startsWith("Bod$BezTextu@"));
    }
}
