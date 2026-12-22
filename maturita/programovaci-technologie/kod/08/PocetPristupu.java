import java.io.*;
import java.nio.file.*;

public class PocetPristupu {
    static int pozadavky;       // kolikrát si program řekl o data ze souboru

    static InputStream otevri(String cesta) throws IOException {
        return new FileInputStream(cesta) {
            public int read() throws IOException { pozadavky++; return super.read(); }
            public int read(byte[] b, int od, int n) throws IOException { pozadavky++; return super.read(b, od, n); }
        };
    }

    static void precti(InputStream in) throws IOException {
        pozadavky = 0;
        int bajtu = 0;
        while (in.read() != -1) bajtu++;
        in.close();
        System.out.println(bajtu + " bajtů, požadavků na soubor: " + pozadavky);
    }

    public static void main(String[] args) throws IOException {
        Files.write(Path.of("data.bin"), new byte[100_000]);
        precti(otevri("data.bin"));
        precti(new BufferedInputStream(otevri("data.bin")));
    }
}
