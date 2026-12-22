package pocitadlo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class PocitadloController {
    @FXML
    private Label lbl_pocet;

    private int pocet = 0;                  // stav aplikace

    @FXML
    private void initialize() {             // jednou, po načtení FXML
        prekresli();
    }

    @FXML
    private void klik(ActionEvent e) {      // společná pro tři tlačítka
        String id = ((Button) e.getSource()).getId();
        switch (id) {
            case "btn_pridej":
                if (pocet < 10) pocet++;
                break;
            case "btn_uber":
                if (pocet > -10) pocet--;
                break;
            case "btn_reset":
                pocet = 0;
                break;
        }
        prekresli();
    }

    private void prekresli() {              // jediné místo, které mění okno
        lbl_pocet.setText(Integer.toString(pocet));
        if (pocet <= -4) lbl_pocet.setTextFill(Color.BLUE);
        else if (pocet >= 4) lbl_pocet.setTextFill(Color.RED);
        else lbl_pocet.setTextFill(Color.BLACK);
    }
}
