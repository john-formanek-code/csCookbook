package gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class DlouhyVypocet {
    @FXML
    private Button btn_spust;
    @FXML
    private Label lbl_vysledek;

    @FXML
    private void spust() {
        btn_spust.setDisable(true);
        new Thread(() -> {
            long vysledek = pocitej();              // běží vedle, okno zatím reaguje
            Platform.runLater(() -> {               // okno smí měnit jen jeho vlákno
                lbl_vysledek.setText(Long.toString(vysledek));
                btn_spust.setDisable(false);
            });
        }).start();
    }

    private long pocitej() {
        long soucet = 0;
        for (long i = 0; i < 3_000_000_000L; i++) soucet += i % 7;
        return soucet;
    }
}
