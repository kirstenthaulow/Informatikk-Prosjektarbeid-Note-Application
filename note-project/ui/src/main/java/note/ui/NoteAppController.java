package note.ui;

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
import note.persistence.NoteHandler;
import note.core.Note;


import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NoteAppController {

    private Note note;
    private NoteHandler noteHandler;

    @FXML
    private TextArea noteArea; // Knyttet til fx:id i FXML

    @FXML
    private ListView<String> noteListView; // Knyttet til fx:id i FXML

    @FXML
    private Label savedNoteLabel; // Knyttet til fx:id i FXML

    @FXML
    private TextField titleArea;

    @FXML
    private TextField searchField;

    @FXML
    private Button deleteButton;


    @FXML
    public void initialize() {
        // note = new Note();
        noteHandler = new NoteHandler();
        System.out.println("Controller init");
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
            savedNoteLabel.setText("Your new note is saved");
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

        NoteAppController controller = loader.getController(); // Få tak i kontrolleren for den nye scenen
        controller.showAllNotes();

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
        Platform.runLater(() -> {
            try {
                List<Note> notes = noteHandler.readAllNotesFromJson("notes.json");
                System.out.println("Notes fetched: " + notes);
    
                ObservableList<String> noteList = FXCollections.observableArrayList();
                for (Note note : notes) {
                    noteList.add(note.toString());
                }
    
                System.out.println("Notater i liste" + noteList);
                noteListView.setItems(noteList); // Sett listen kun én gang
                
            } catch (Exception e) {
                System.err.println("An error occurred while reading notes: " + e.getMessage());
            }
        });
    }

    @FXML
    private void filterNotes() {
    String searchText = searchField.getText().toLowerCase(); 

    try {
        List<Note> notes = noteHandler.readAllNotesFromJson("notes.json");
        ObservableList<String> filteredNotes = FXCollections.observableArrayList();

        for (Note note : notes) {
            if (note.getTitle().toLowerCase().contains(searchText) || 
                note.getContent().toLowerCase().contains(searchText)) { 
 
                filteredNotes.add(note.toString());
            }
        }

        noteListView.setItems(filteredNotes);
    } catch (IOException e) {
        System.err.println("An error occurred while reading notes: " + e.getMessage());
    }
}

@FXML
private void deleteNote() {
    String selectedNote = noteListView.getSelectionModel().getSelectedItem();

    if (selectedNote == null) {
        System.out.println("Ingen notat valgt for sletting");
        return;
    }

    // Splitter opp teksten for å få tak i tidsstempelet
    String[] noteParts = selectedNote.split("\\| ");
    String timeStamp = noteParts[2]; // Henter ut tidsstempelet

    try {
        boolean deleted = noteHandler.deleteNoteFromJson(timeStamp, "notes.json");

        if (deleted) {
            noteListView.getItems().remove(selectedNote); // Fjern notatet fra UI
            savedNoteLabel.setText("Notat slettet");
        } else {
            savedNoteLabel.setText("Notat ikke funnet");
        }

    } catch (IOException e) {
        System.out.println("Feil ved sletting av notat: " + e.getMessage());
    }
}




    
}
