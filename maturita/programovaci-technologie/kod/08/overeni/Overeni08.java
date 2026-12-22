import java.io.*;
import java.nio.charset.*;
import java.nio.file.*;

/** Ověření tvrzení v kapitole 08. Do textu se nesází. */
public class Overeni08 {
    static String hex(byte[] d) { StringBuilder s = new StringBuilder(); for (byte b : d) s.append(String.format("%02X ", b)); return s.toString().trim(); }
    static void bez(int n) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("bez.txt"));
        for (int i = 0; i < n; i++) bw.write('x');
        System.out.println("bez close, znaků " + n + ": " + new File("bez.txt").length());
        bw.close();
        System.out.println("po close: " + new File("bez.txt").length());
    }
    public static void main(String[] args) throws Exception {
        bez(4); bez(20000);
        System.out.println(hex("žák".getBytes("UTF-8")) + " | " + hex("žák".getBytes("windows-1250")));
        System.out.println("File bez souboru: " + new File("nic.txt").exists() + " " + new File("nic.txt").length());
        // obrázek přes znakový proud
        byte[] jpg = { (byte) 0xFF, (byte) 0xD8, (byte) 0xFF, 0x41 };
        Files.write(Path.of("a.jpg"), jpg);
        try (Reader r = new FileReader("a.jpg", StandardCharsets.UTF_8); Writer w = new FileWriter("b.jpg", StandardCharsets.UTF_8)) {
            int c; while ((c = r.read()) != -1) w.write(c);
        }
        System.out.println("obrázek přes znaky: " + hex(Files.readAllBytes(Path.of("b.jpg"))));
        // FileWriter vyprázdní soubor už při otevření
        Files.writeString(Path.of("v.txt"), "obsah");
        FileWriter fw = new FileWriter("v.txt"); System.out.println("po otevření k zápisu: " + new File("v.txt").length()); fw.close();
        try { fw.write("x"); } catch (IOException e) { System.out.println("zápis po zavření: " + e); }
        try { new FileWriter("neni/slozka.txt"); } catch (IOException e) { System.out.println("chybí složka: " + e.getClass().getSimpleName()); }
        try { new FileReader("."); } catch (IOException e) { System.out.println("složka místo souboru: " + e.getClass().getSimpleName()); }
        Files.writeString(Path.of("r.txt"), "a\n\nb"); 
        try (BufferedReader br = new BufferedReader(new FileReader("r.txt"))) { for (int i = 0; i < 4; i++) System.out.print("[" + br.readLine() + "]"); System.out.println(); }
        // zápis doprostřed přepisuje, nevkládá
        Files.writeString(Path.of("p.txt"), "Eva;5\nJan;7\n");
        try (RandomAccessFile f = new RandomAccessFile("p.txt", "rw")) { f.seek(4); f.writeBytes("10"); }
        System.out.println(Files.readString(Path.of("p.txt")).replace("\n", "|"));
        System.out.println(new File("p.txt").delete() + " " + new File("p.txt").delete() + " " + new File("nova").createNewFile() + " " + new File("nova").createNewFile());
        try (RandomAccessFile f = new RandomAccessFile("nova", "r")) { f.readInt(); } catch (EOFException e) { System.out.println("EOFException"); }
        try (DataOutputStream d = new DataOutputStream(new FileOutputStream("d.bin"))) { d.writeDouble(3.14); d.writeUTF("žák"); d.writeBoolean(true); }
        System.out.println("double+UTF+boolean: " + new File("d.bin").length());
        PrintWriter pw = new PrintWriter("pw.txt"); pw.close(); pw.println("x"); System.out.println("checkError: " + pw.checkError());
        System.out.println("P6: " + (512 * 512 * 3 + 15) + ", P3/P6 " + 3146255.0 / 786447);
    }
}
