package note.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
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
            noteHandler.write(text, "notes.txt"); 
        } catch (Exception e) {
            System.err.println("An error happened while saving note: " + e.getMessage());
        }

        saveNote();
    }

        public void switchToScene2(ActionEvent event) throws Exception {
        FXMLLoader loader2 = new FXMLLoader(getClass().getResource("/note/ui/allNotes.fxml"));
        Parent scene2Root = loader2.load();

        Stage stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene2 = new Scene(scene2Root);

        stage2.setScene(scene2);

        stage2.show();

    }

    @FXML
    private String getAllNotes(){
        return noteHandler.readAllNotes("notes.txt");
    }

    @FXML
    private void showAllNotes(){
        savedNoteLabel.setText(getAllNotes());
    }



    
}
