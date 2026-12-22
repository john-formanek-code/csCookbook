import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class Rad {
    @FXML
    private Label lbl_vysledek;
    @FXML
    Button btn_pridej;
    @FXML
    Button btn_pet;

    public Rad() {
        System.out.println("konstruktor: lbl_vysledek = " + lbl_vysledek);
    }

    @FXML
    private void initialize() {
        System.out.println("initialize: lbl_vysledek = " + (lbl_vysledek == null ? null : lbl_vysledek.getText()));
    }

    @FXML
    private void klik(ActionEvent e) {
        System.out.println("getId = " + ((Button) e.getSource()).getId());
        lbl_vysledek.setText("1");
    }

    private void soukroma(ActionEvent e) {
    }
}
