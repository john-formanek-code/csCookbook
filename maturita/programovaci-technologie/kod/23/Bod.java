import java.util.Objects;

public class Bod {
    private final int x;
    private final int y;

    public Bod(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bod b = (Bod) o;
        return x == b.x && y == b.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);          // ze stejných atributů
    }
}
