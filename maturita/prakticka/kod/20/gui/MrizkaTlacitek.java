package gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class MrizkaTlacitek {
    @FXML
    private GridPane grd_klavesy;
    @FXML
    private Label lbl_displej;

    @FXML
    private void initialize() {
        for (int i = 0; i < 9; i++) {
            int cislice = i + 1;            // pro každé tlačítko nová proměnná
            Button b = new Button(Integer.toString(cislice));
            b.setOnAction(e -> stisk(cislice));
            grd_klavesy.add(b, i % 3, i / 3);   // prvek, sloupec, řádek
        }
    }

    private void stisk(int cislice) {
        lbl_displej.setText(lbl_displej.getText() + cislice);
    }
}
