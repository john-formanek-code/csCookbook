package gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DetailController {
    @FXML
    private Label lbl_jmeno;

    void nastav(Kontakt k) {
        lbl_jmeno.setText(k.getJmeno());
    }
}
