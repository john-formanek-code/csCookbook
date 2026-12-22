package gui;

import java.util.Optional;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class AdresarController {
    @FXML
    private TextField tf_jmeno;
    @FXML
    private ListView<String> lv_kontakty;

    private ObservableList<String> kontakty = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        lv_kontakty.setItems(kontakty);     // od teď stačí měnit seznam
    }

    @FXML
    private void pridej() {
        String jmeno = tf_jmeno.getText().trim();
        if (jmeno.isEmpty()) return;
        kontakty.add(jmeno);
        tf_jmeno.clear();
    }

    @FXML
    private void odeber() {
        String vybrany = lv_kontakty.getSelectionModel().getSelectedItem();
        if (vybrany == null) return;        // nic není vybrané
        Alert dotaz = new Alert(AlertType.CONFIRMATION, "Smazat " + vybrany + "?");
        Optional<ButtonType> odpoved = dotaz.showAndWait();
        if (odpoved.isPresent() && odpoved.get() == ButtonType.OK) {
            kontakty.remove(vybrany);
        }
    }
}
