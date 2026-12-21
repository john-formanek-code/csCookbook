package app;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class RgbController {

    @FXML
    private Pane pln_barva;

    @FXML
    private Label lbl_rgb;

    @FXML
    private ToggleGroup tg_barva;

    @FXML
    private RadioButton rb_red;

    @FXML
    private RadioButton rb_green;

    @FXML
    private RadioButton rb_blue;

    @FXML
    private Slider sld_hodnota;

    @FXML
    private Label lbl_hodnota;

    // každá složka si pamatuje svou hodnotu, i když zrovna není vybraná
    private int red = 0;
    private int green = 0;
    private int blue = 0;

    @FXML
    private void initialize() {

        // posun slideru -> změní se jen ta složka, která je vybraná
        sld_hodnota.valueProperty().addListener((obs, stara, nova) -> {
            int hodnota = nova.intValue();

            if (rb_red.isSelected()) {
                red = hodnota;
            } else if (rb_green.isSelected()) {
                green = hodnota;
            } else {
                blue = hodnota;
            }

            lbl_hodnota.setText(String.valueOf(hodnota));
            prebarvi();
        });

        // přepnutí barvy -> slider skočí na uloženou hodnotu té barvy
        tg_barva.selectedToggleProperty().addListener((obs, stary, novy) -> {
            sld_hodnota.getStyleClass().removeAll("cervena", "zelena", "modra");

            if (rb_red.isSelected()) {
                sld_hodnota.setValue(red);
                sld_hodnota.getStyleClass().add("cervena");
            } else if (rb_green.isSelected()) {
                sld_hodnota.setValue(green);
                sld_hodnota.getStyleClass().add("zelena");
            } else {
                sld_hodnota.setValue(blue);
                sld_hodnota.getStyleClass().add("modra");
            }

            lbl_hodnota.setText(String.valueOf((int) sld_hodnota.getValue()));
        });

        // panel obarvíme hned na začátku, ať není prázdný
        prebarvi();
    }

    private void prebarvi() {
        pln_barva.setBackground(
                new Background(
                        new BackgroundFill(Color.rgb(red, green, blue), CornerRadii.EMPTY, Insets.EMPTY)));

        lbl_rgb.setText("rgb(" + red + ", " + green + ", " + blue + ")");
    }
}
