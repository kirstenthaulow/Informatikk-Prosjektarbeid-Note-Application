package note.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.persistence.NoteHandler;
import note.core.Note;


import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class NoteAppController {

    private Note note;
    private NoteHandler noteHandler;

    @FXML
    private TextArea noteArea; // Knyttet til fx:id i FXML

    @FXML
    private ListView<String> listView; // Knyttet til fx:id i FXML

    @FXML
    private Label savedNoteLabel; // Knyttet til fx:id i FXML

    @FXML
    private TextField titleArea;


    @FXML
    public void initialize() {
        // note = new Note();
        noteHandler = new NoteHandler();
    }

    // Method to save the note and update the display label
    @FXML
    private void saveNote() {
        savedNoteLabel.setText("Your new note is saved");
    }

    @FXML
    private void saveText() {
        Map<String, String> noteData = new HashMap<>();

        this.note = new Note(titleArea.getText(), noteArea.getText()); // Create a new Note object

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        // Format the LocalDateTime
        String formattedDateTime = note.getTimeStamp().format(formatter);

        noteData.put("timeStamp", formattedDateTime); // Store the note content
        noteData.put("content", note.getContent()); // Store the note content
        noteData.put("title", note.getTitle()); // Store the note content
        

        // Save the note to the JSON file and update the display label
        try {
            System.out.println("saveText()-----------------------");
            noteHandler.writeToJson(noteData, "notes.json");
            saveNote(); // Save and display the note
            System.out.println("Your note has been saved to notes.json");
        } catch (IOException e) {
            System.err.println("An error occurred while saving note: " + e.getMessage());
        }
    }

    @FXML
    private void switchToScene2(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/allNotes.fxml"));
        Parent sceneRoot = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(sceneRoot);

        stage.setScene(scene);

        stage.show();

    }

    @FXML
    private void switchToScene1(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/mainview.fxml"));
        Parent sceneRoot = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(sceneRoot);

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    private void showAllNotes() {
        
        try {
            savedNoteLabel.setText(noteHandler.readAllNotesFromJson("notes.json"));
        } catch (IOException e) {
            System.err.println("An error occurred while reading notes: " + e.getMessage());
            savedNoteLabel.setText("Error reading notes.");
        }
    }
}
