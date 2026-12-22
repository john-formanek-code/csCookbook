package gui;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class BarvaController {
    @FXML
    private Pane pnl_barva;
    @FXML
    private RadioButton rad_red;
    @FXML
    private RadioButton rad_green;
    @FXML
    private Slider sld_hodnota;
    @FXML
    private Label lbl_hodnota;

    private int red = 0;
    private int green = 0;

    @FXML
    private void initialize() {
        sld_hodnota.valueProperty().addListener((obs, stara, nova) -> {
            if (rad_red.isSelected()) red = nova.intValue();
            else green = nova.intValue();
            prekresli();
        });
        prekresli();
    }

    @FXML
    private void prepnuto() {               // onAction obou přepínačů
        sld_hodnota.setValue(rad_red.isSelected() ? red : green);
    }

    private void prekresli() {
        lbl_hodnota.setText(red + ", " + green);
        Color barva = Color.rgb(red, green, 0);
        pnl_barva.setBackground(new Background(
                new BackgroundFill(barva, CornerRadii.EMPTY, Insets.EMPTY)));
    }
}
