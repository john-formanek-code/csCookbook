module RgbPrepinac {
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;

    opens app to javafx.fxml;
    exports app;
}
