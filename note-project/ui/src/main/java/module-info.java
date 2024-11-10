module note.ui {
    requires transitive note.core;
    requires note.persistence;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    exports note.access;

    opens note.ui to javafx.graphics, javafx.fxml;
}