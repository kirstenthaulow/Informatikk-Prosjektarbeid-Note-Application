module note.ui {
    requires note.core;
    requires note.persistence;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens note.ui to javafx.graphics, javafx.fxml;
}
