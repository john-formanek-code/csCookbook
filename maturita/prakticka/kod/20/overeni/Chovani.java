import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonBase;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

/** Chování popsané v kapitole: načte FXML, „kliká“ přes fire() a měří tiky. Okno se neotevírá. Parametry: složky s FXML. */
public class Chovani {
    static Parent nacti(String cesta) {
        try {
            return FXMLLoader.load(new File(cesta).toURI().toURL());
        } catch (Exception e) {
            throw new RuntimeException(cesta, e);
        }
    }

    static String text(Parent p, String id) {
        return ((Label) p.lookup(id)).getText();
    }

    static void klik(Parent p, String id) {
        ((ButtonBase) p.lookup(id)).fire();
    }

    public static void main(String[] a) throws Exception {
        String kod = a[0], skola = a[1];
        CountDownLatch konec = new CountDownLatch(1);
        Platform.startup(() -> {
            Parent p = nacti(kod + "/pocitadlo/Pocitadlo.fxml");
            for (String t : "- btn_pridej btn_pridej btn_pridej btn_pridej btn_reset btn_uber".split(" ")) {
                if (!t.equals("-")) klik(p, "#" + t);
                System.out.println("  " + t + " -> " + text(p, "#lbl_pocet") + " " + ((Label) p.lookup("#lbl_pocet")).getTextFill());
            }
            klik(p, "#btn_reset");
            p.getStylesheets().add(new File(kod + "/gui/styl.css").toURI().toString());
            new Scene(p);
            p.applyCss();
            System.out.println("CSS: písmo popisku " + ((Label) p.lookup("#lbl_pocet")).getFont().getSize()
                    + ", text tlačítka reset " + ((ButtonBase) p.lookup("#btn_reset")).getTextFill());
            for (int i = 0; i < 12; i++) klik(p, "#btn_pridej");
            System.out.println("počítadlo po 12x Přidat: " + text(p, "#lbl_pocet") + " " + ((Label) p.lookup("#lbl_pocet")).getTextFill());
            klik(p, "#btn_reset");
            klik(p, "#btn_uber");
            System.out.println("reset a ubrat: " + text(p, "#lbl_pocet"));

            for (String f : new String[]{"Kalkulacka", "Odpocet", "Adresar", "Vazby", "Tabulka", "Detail", "Obrazek"}) {
                Parent q = nacti(kod + "/overeni/fxml/" + f + ".fxml");
                System.out.println("načteno " + f + " " + (f.equals("Obrazek") ? "id=" + q.getChildrenUnmodifiable().get(0).getId() : ""));
                if (f.equals("Vazby")) {
                    ((Slider) q.lookup("#sld_red")).setValue(127.6);
                    System.out.print("  vazba slider: " + text(q, "#lbl_red") + ", tlačítko vypnuté " + q.lookup("#btn_uloz").isDisable());
                    ((TextField) q.lookup("#tf_jmeno")).setText("x");
                    System.out.println(", po zápisu " + q.lookup("#btn_uloz").isDisable());
                }
                if (f.equals("Kalkulacka")) {
                    String[][] v = {{"7", "2"}, {"3,5", "2"}, {"7", "0"}, {"abc", ""}, {"", "2"}};
                    for (String[] x : v) {
                        TextField t1 = (TextField) q.lookup("#tf_prvni"), t2 = (TextField) q.lookup("#tf_druhy");
                        t1.setText(x[0]);
                        t2.setText(x[1]);
                        for (Node n : q.getChildrenUnmodifiable()) if (n instanceof ButtonBase) ((ButtonBase) n).fire();
                        System.out.println("  " + x[0] + " / " + x[1] + " = " + text(q, "#lbl_vysledek") + " | styl1 '" + t1.getStyle() + "' styl2 '" + t2.getStyle() + "'");
                    }
                }
                if (f.equals("Adresar")) {
                    ((TextField) q.lookup("#tf_jmeno")).setText("  Nováková ");
                    klik(q, "#pridej");
                    System.out.println("  seznam: " + ((ListView<?>) q.lookup("#lv_kontakty")).getItems());
                }
                if (f.equals("Tabulka")) {
                    TableView<?> t = (TableView<?>) q.lookup("#tab_kontakty");
                    System.out.println("  buňka: " + t.getColumns().get(1).getCellData(0));
                }
            }

            Parent g = nacti(kod + "/overeni/fxml/Mrizka.fxml");
            GridPane gp = (GridPane) g.lookup("#grd_klavesy");
            Node paty = gp.getChildren().get(4);
            ((ButtonBase) paty).fire();
            ((ButtonBase) gp.getChildren().get(8)).fire();
            System.out.println("mřížka: displej " + text(g, "#lbl_displej") + ", pátý prvek sloupec " + GridPane.getColumnIndex(paty) + " řádek " + GridPane.getRowIndex(paty));

            Parent m = nacti(kod + "/gui/Prepinace.fxml");
            Slider s = (Slider) m.lookup("#sld_hodnota");
            s.setValue(200);
            System.out.print("barva: " + text(m, "#lbl_hodnota"));
            klik(m, "#rad_green");
            System.out.print(" | " + s.getValue() + " " + text(m, "#lbl_hodnota"));
            s.setValue(100);
            System.out.print(" | " + text(m, "#lbl_hodnota"));
            klik(m, "#rad_red");
            System.out.println(" | " + s.getValue() + " " + text(m, "#lbl_hodnota"));

            Parent c2 = nacti(skola + "/04_ColorMixer2/src/colorMixer2/ColorMixer2.fxml");
            Slider s2 = (Slider) c2.lookup("#sld_color");
            s2.setValue(200);
            klik(c2, "#rad_green");
            System.out.print("školní mixer: po přepnutí na green slider " + s2.getValue() + ", label " + text(c2, "#lbl_value"));
            s2.setValue(100);
            klik(c2, "#rad_red");
            System.out.println("; zpět na red slider " + s2.getValue() + ", pozadí "
                    + ((Label) c2.lookup("#lbl_color")).getBackground().getFills().get(0).getFill());

            for (String f : new String[]{"01_HelloWorld/src/helloWorld/HelloWorld", "02_Counter/src/fx_counter/Counter", "03_ColorMixer/src/colorMixer/ColorMixer",
                    "05_KVZ/src/kvz/KVZ", "06_Calculator/src/calculator/Calculator", "07_KNP/src/knp/KNP", "08_VideoStop/src/videoStop/VideoStop", "10_Lakatos/src/lakatos/Lakatos"}) {
                nacti(skola + "/" + f + ".fxml");
                System.out.println("školní " + f + " načteno");
            }
            Parent k = nacti(skola + "/06_Calculator/src/calculator/Calculator.fxml");
            ((TextField) k.lookup("#tf_prvni")).setText("5");
            ((TextField) k.lookup("#tf_druhy")).setText("0");
            klik(k, "#btn_podil");
            System.out.println("školní kalkulačka 5/0: " + text(k, "#lbl_vysledek"));

            ComboBox<String> cb = new ComboBox<>();
            cb.getItems().addAll("Kámen", "Nůžky");
            System.out.println("ComboBox bez volby: " + cb.getValue());
            cb.setValue(cb.getItems().get(0));
            System.out.println("ComboBox s volbou: " + cb.getValue());
            ObservableList<String> o = FXCollections.observableArrayList("a");
            ListView<String> lv = new ListView<>(o);
            o.add("b");
            System.out.println("ListView vidí: " + lv.getItems() + ", výběr " + lv.getSelectionModel().getSelectedItem());

            long[] t0 = {System.nanoTime()};
            int[] n = {0};
            Timeline tl = new Timeline();
            tl.getKeyFrames().add(new KeyFrame(Duration.millis(200), ev -> {
                n[0]++;
                System.out.println("tik " + n[0] + " asi v " + Math.round((System.nanoTime() - t0[0]) / 1e8) * 100 + " ms");
                if (n[0] == 1) {
                    try {
                        tl.setCycleCount(Animation.INDEFINITE);
                        System.out.println("  setCycleCount za běhu prošlo bez výjimky");
                    } catch (RuntimeException e) {
                        System.out.println("  setCycleCount za běhu: " + e);
                    }
                }
            }));
            tl.setCycleCount(3);
            tl.setOnFinished(ev -> System.out.println("onFinished po " + n[0] + " ticích"));
            tl.play();
        });
        Thread.sleep(2500);
        Platform.exit();
    }
}
