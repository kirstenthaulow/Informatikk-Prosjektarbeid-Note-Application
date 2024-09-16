package note.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import note.core.Note;

public class NoteAppController {

    private Note note;

    @FXML
    private TextArea noteArea; // Knyttet til fx:id i FXML

    @FXML
    private Label savedNoteLabel; // Knyttet til fx:id i FXML

    // Metode for å "lagre" notatet ved å vise det i en Label
    @FXML
    private void saveNote() {
        String noteContent = noteArea.getText();
        savedNoteLabel.setText("ditt nye notat er:\n" + noteContent); // Vis notatet i Label
    }

    @FXML
    private int countCharacters(){
        String text = noteArea.getText();
        return note.countCharacters(text);
    }

    
}
