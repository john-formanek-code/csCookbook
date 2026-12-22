package gui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class OdpocetController {
    private static final int DELKA = 10;

    @FXML
    private Label lbl_cas;
    @FXML
    private Button btn_start;

    private int zbyva;
    private Timeline tl;

    @FXML
    private void initialize() {
        tl = new Timeline(new KeyFrame(Duration.seconds(1), ev -> tik()));
        tl.setCycleCount(DELKA);            // deset tiků a dost
    }

    @FXML
    private void start() {
        zbyva = DELKA;
        lbl_cas.setText("Čas: " + zbyva);
        btn_start.setDisable(true);         // za běhu už nejde stisknout
        tl.playFromStart();
    }

    private void tik() {
        zbyva--;
        lbl_cas.setText("Čas: " + zbyva);
        if (zbyva == 0) {
            lbl_cas.setText("Konec");
            btn_start.setDisable(false);
        }
    }
}
