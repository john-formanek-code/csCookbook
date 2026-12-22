package gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class KalkulackaController {
    @FXML
    private TextField tf_prvni;
    @FXML
    private TextField tf_druhy;
    @FXML
    private Label lbl_vysledek;

    // vrátí číslo z pole, chybné pole orámuje červeně a výjimku pošle dál
    private double nactiCislo(TextField tf) {
        try {
            return Double.parseDouble(tf.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            tf.setStyle("-fx-border-color: red;");
            throw e;
        }
    }

    @FXML
    private void vydel() {
        tf_prvni.setStyle("");              // zruš označení z minulého pokusu
        tf_druhy.setStyle("");
        lbl_vysledek.setText("");           // starý výsledek už neplatí
        try {
            double a = nactiCislo(tf_prvni);
            double b = nactiCislo(tf_druhy);
            if (b == 0) {
                lbl_vysledek.setText("Nulou dělit nejde");
                return;
            }
            lbl_vysledek.setText(String.format("%.2f", a / b));
        } catch (NumberFormatException e) {
            lbl_vysledek.setText("Zadej číslo");
        }
    }
}
