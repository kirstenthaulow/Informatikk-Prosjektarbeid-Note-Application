package note.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import note.core.Note;
import note.core.NoteHandler;

public class NoteAppController {

    private Note note;
    private NoteHandler noteHandler;

    @FXML
    private TextArea noteArea; // Knyttet til fx:id i FXML

    @FXML
    private Label savedNoteLabel; // Knyttet til fx:id i FXML

    @FXML
    public void initialize() {
    note = new Note(); // Initialize note
    noteHandler = new NoteHandler(); // Initialize noteHandler
}

    // Metode for å "lagre" notatet ved å vise det i en Label
    @FXML
    private void saveNote() {
        String noteContent = noteArea.getText();
        savedNoteLabel.setText("Your new note is:\n" + noteContent); // Vis notatet i Label
    }

    @FXML
    private int countCharacters(){
        String text = noteArea.getText();
        return note.countCharacters(text);
    }

    @FXML
    private void saveText(){
        String text = noteArea.getText();
        try {
            noteHandler.write(text, "note-project/ui/src/main/data/notes.txt"); 
        } catch (Exception e) {
            System.err.println("An error happened while saving note: " + e.getMessage());
        }

        saveNote();
    }

    @FXML
    private String getAllNotes(){
        return noteHandler.readAllNotes("note-project/ui/src/main/data/notes.txt");
    }

    @FXML
    private void showAllNotes(){
        savedNoteLabel.setText(getAllNotes());
    }



    
}
