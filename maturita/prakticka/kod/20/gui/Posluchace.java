package gui;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.Slider;

public class Posluchace {
    private Slider sld_red = new Slider(0, 255, 0);
    private int red = 0;

    void anonymniTrida() {
        sld_red.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> obs,
                    Number stara, Number nova) {
                red = nova.intValue();
            }
        });
    }

    void lambda() {
        sld_red.valueProperty().addListener((obs, stara, nova) -> red = nova.intValue());
    }
}
