module note.ui {
    requires note.core;
    requires javafx.controls;
    requires javafx.fxml;

    opens note.ui to javafx.graphics, javafx.fxml;
}
