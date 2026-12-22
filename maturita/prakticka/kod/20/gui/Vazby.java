package gui;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class Vazby {
    @FXML
    private Slider sld_red;
    @FXML
    private Label lbl_red;
    @FXML
    private TextField tf_jmeno;
    @FXML
    private Button btn_uloz;

    @FXML
    private void initialize() {
        lbl_red.textProperty().bind(Bindings.format("%.0f", sld_red.valueProperty()));
        btn_uloz.disableProperty().bind(tf_jmeno.textProperty().isEmpty());
    }
}
