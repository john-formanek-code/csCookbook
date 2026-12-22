package gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class TabulkaController {
    @FXML
    private TableView<Kontakt> tab_kontakty;
    @FXML
    private TableColumn<Kontakt, String> sl_jmeno;
    @FXML
    private TableColumn<Kontakt, String> sl_telefon;

    private ObservableList<Kontakt> kontakty = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        sl_jmeno.setCellValueFactory(
                r -> new SimpleStringProperty(r.getValue().getJmeno()));
        sl_telefon.setCellValueFactory(
                r -> new SimpleStringProperty(r.getValue().getTelefon()));
        tab_kontakty.setItems(kontakty);
        kontakty.add(new Kontakt("Nováková", "777 123 456"));
    }
}
