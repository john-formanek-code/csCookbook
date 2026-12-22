import java.io.File;
import java.util.concurrent.CountDownLatch;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/** Hlášky citované v kapitole. Okno se neotevírá, běží jen toolkit (na Linuxu: xvfb-run java -Dprism.order=sw … Hlasky slozka). */
public class Hlasky {
    static void vypis(Throwable t) {
        for (Throwable x = t; x != null; x = x.getCause()) {
            System.out.println("  " + x.getClass().getName() + ": " + String.valueOf(x.getMessage()).trim().split("\n")[0]);
        }
    }

    static void zkus(String nazev, Runnable r) {
        System.out.println("== " + nazev);
        try {
            r.run();
            System.out.println("  OK");
        } catch (Throwable t) {
            vypis(t.getMessage() != null && t.getMessage().startsWith("obal") ? t.getCause() : t);
        }
    }

    static void nacti(File f) {
        try {
            FXMLLoader l = new FXMLLoader(f.exists() ? f.toURI().toURL() : null);
            l.load();
            Rad r = l.getController();
            if (r != null && r.btn_pridej != null) r.btn_pridej.fire();
            if (r != null && r.btn_pet != null) r.btn_pet.fire();
        } catch (Exception e) {
            throw new RuntimeException("obal", e);
        }
    }

    public static void main(String[] args) throws Exception {
        CountDownLatch konec = new CountDownLatch(1);
        Platform.startup(() -> {
            for (String n : new String[]{"ok", "preklep", "bezanotace", "bezcontrolleru", "spatnycontroller", "jinytyp",
                    "bezimportu", "spatneid", "verze", "neexistuje"}) {
                zkus(n, () -> nacti(new File(args[0], n + ".fxml")));
            }
            zkus("static load(null)", () -> {
                try {
                    FXMLLoader.load(Hlasky.class.getResource("neni.fxml"));
                } catch (java.io.IOException e) {
                    throw new RuntimeException("obal", e);
                }
            });
            zkus("stejny uzel dvakrat", () -> {
                Button b = new Button();
                new VBox(b).getChildren().add(b);
            });
            zkus("zmena navazane vlastnosti", () -> {
                TextField t = new TextField("a");
                Label l = new Label();
                l.textProperty().bind(t.textProperty());
                t.setText("b");
                System.out.println("  label: " + l.getText());
                l.setText("c");
            });
            konec.countDown();
        });
        konec.await();
        Platform.exit();
    }
}
