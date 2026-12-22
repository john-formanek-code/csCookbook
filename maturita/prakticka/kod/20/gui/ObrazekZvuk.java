package gui;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class ObrazekZvuk {
    @FXML
    private ImageView imgv_terc;

    private MediaPlayer player;             // atribut, ne lokální proměnná

    @FXML
    private void initialize() {
        String cesta = getClass().getResource("terc.png").toExternalForm();
        imgv_terc.setImage(new Image(cesta));
    }

    @FXML
    private void prehraj() {
        if (player != null) player.stop();  // předchozí zvuk utni
        String cesta = getClass().getResource("zasah.mp3").toExternalForm();
        player = new MediaPlayer(new Media(cesta));
        player.play();
    }
}
