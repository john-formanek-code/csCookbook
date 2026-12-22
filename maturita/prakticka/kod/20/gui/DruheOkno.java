package gui;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DruheOkno {
    // otevře okno s detailem a předá mu kontakt
    void otevriDetail(Kontakt vybrany) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Detail.fxml"));
        Parent root = loader.load();                      // controller vzniká tady
        DetailController detail = loader.getController();
        detail.nastav(vybrany);

        Stage okno = new Stage();
        okno.setScene(new Scene(root));
        okno.initModality(Modality.APPLICATION_MODAL);    // hlavní okno počká
        okno.showAndWait();
    }
}
