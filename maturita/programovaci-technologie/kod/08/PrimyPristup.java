import java.io.*;

public class PrimyPristup {
    static final int DELKA = 4;                 // jeden záznam = int = 4 bajty

    static int precti(RandomAccessFile f, int poradi) throws IOException {
        f.seek((long) poradi * DELKA);          // skok rovnou na záznam
        return f.readInt();
    }

    static void prepis(RandomAccessFile f, int poradi, int hodnota) throws IOException {
        f.seek((long) poradi * DELKA);
        f.writeInt(hodnota);                    // ostatní záznamy zůstanou
    }

    public static void main(String[] args) throws IOException {
        try (RandomAccessFile f = new RandomAccessFile("body.dat", "rw")) {
            for (int i = 0; i < 1000; i++) f.writeInt(i * 10);
            System.out.println("záznam 700: " + precti(f, 700));
            prepis(f, 700, -1);
            System.out.println("záznam 700: " + precti(f, 700));
            System.out.println("záznam 701: " + precti(f, 701));
            System.out.println("délka souboru: " + f.length());
        }
    }
}
