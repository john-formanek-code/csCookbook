import java.io.*;
import java.nio.file.*;
import java.util.Arrays;

public class KopieSouboru {
    static void kopiruj(String odkud, String kam) throws IOException {
        try (InputStream in = new BufferedInputStream(new FileInputStream(odkud));
             OutputStream out = new BufferedOutputStream(new FileOutputStream(kam))) {
            int b;
            while ((b = in.read()) != -1) {     // -1 = konec souboru
                out.write(b);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        byte[] obrazek = { (byte) 0x89, 'P', 'N', 'G', 0, (byte) 0xFF, 10 };
        Files.write(Path.of("puvodni.png"), obrazek);
        kopiruj("puvodni.png", "kopie.png");
        System.out.println("stejné: " + Arrays.equals(obrazek, Files.readAllBytes(Path.of("kopie.png"))));
    }
}
