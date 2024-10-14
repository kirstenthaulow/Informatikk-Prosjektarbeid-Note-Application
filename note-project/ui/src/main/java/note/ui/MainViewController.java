package note.ui;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.core.Note;
import note.persistence.NoteHandler;

public class MainViewController {
    
    private Note note;
    private NoteHandler noteHandler;

    @FXML
    private Button saveNoteButton;

    @FXML
    private TextArea noteArea;

    @FXML
    private Button allNotes;

    @FXML
    private Label savedNoteLabel;

    @FXML
    private TextField titleField;




    @FXML
    public void initialize() {
        noteHandler = new NoteHandler();
        System.out.println("Controller init");
    }

    @FXML
    private void saveText() {
        Map<String, String> noteData = new HashMap<>();

        // Create a unique ID for the note
        String noteId = String.valueOf(System.currentTimeMillis());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // Create a new note object
        this.note = new Note(titleField.getText(), noteArea.getText());

        String formattedDateTime = note.getTimeStamp().format(formatter);

        noteData.put("timeStamp", formattedDateTime); // Store the note date
        noteData.put("content", note.getContent()); // Store the note content
        noteData.put("title", note.getTitle()); // Store the note title
        

        // Save the note to the JSON file and update the display label
        try {
            System.out.println("saveText()-----------------------");
            noteHandler.writeToJson(noteData, "notes.json", noteId);
            savedNoteLabel.setText("Your new note is saved");
            System.out.println("Your note has been saved to notes.json");
        } catch (IOException e) {
            System.err.println("An error occurred while saving note: " + e.getMessage());
        }
    }

    @FXML
    private void switchToAllNotes(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/allNotes.fxml"));
        Parent sceneRoot = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(sceneRoot);

        stage.setScene(scene);

        stage.show();

        AllNotesController controller = loader.getController(); // Få tak i kontrolleren for den nye scenen
        controller.showAllNotes();

    }

}


