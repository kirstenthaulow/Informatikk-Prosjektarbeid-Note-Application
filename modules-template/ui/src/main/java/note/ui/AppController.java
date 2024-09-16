package note.ui;

import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Labeled;
import javafx.scene.control.ListView;
import note.core.Note;

public class AppController {

    private Note note;

    public AppController() {
        note = new Note();
    }

    public Note getCalc() {
        return note;
    }

    public void setCalc(Note note) {
        this.note = note;
        
    }

    @FXML
    private ListView<Double> operandsView;

    @FXML
    private Label operandView;

    @FXML
    void initialize() {
        
    }

    
}
