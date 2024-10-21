package note.ui;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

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
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.core.Note;
import note.persistence.NoteHandler;
import note.serializers.NoteTypeAdapter;

public class AllNotesController {
    
    private NoteHandler noteHandler;

    @FXML
    private Button viewNoteButton;

    @FXML
    private Button newNoteButton;

    @FXML
    private TextField searchField;

    @FXML
    private Button searchNoteButton;

    @FXML
    private ListView<Note> noteListView;


    @FXML
    public void initialize() {
        noteHandler = new NoteHandler();
        System.out.println("Controller init");
    }

    @FXML
    private void switchToMainView(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/mainview.fxml"));
        Parent sceneRoot = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(sceneRoot);

        stage.setScene(scene);

        stage.show();
    }

    @FXML
    private void switchToViewNote(ActionEvent event) throws Exception {
        Note selectedNote = noteListView.getSelectionModel().getSelectedItem();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/viewNote.fxml"));
        Parent sceneRoot = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(sceneRoot);

        stage.setScene(scene);

        stage.show();
        
        ViewNoteController controller = loader.getController();
        controller.showSelectedNote(selectedNote);
    }

    @FXML
    protected void showAllNotes() {
        Platform.runLater(() -> {
            try {
                List<Note> notes = noteHandler.readAllNotesFromJson("notes.json");
                System.out.println("Notes fetched: " + notes);
    
                ObservableList<Note> noteList = FXCollections.observableArrayList();
                
                for (Note note : notes) {
                    noteList.add(note);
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
        ObservableList<Note> filteredNotes = FXCollections.observableArrayList();

        for (Note note : notes) {
            if (note.getTitle().toLowerCase().contains(searchText) || 
                note.getContent().toLowerCase().contains(searchText)) { 
 
                filteredNotes.add(note);
            }
        }

        noteListView.setItems(filteredNotes);
    } catch (IOException e) {
        System.err.println("An error occurred while reading notes: " + e.getMessage());
    }
    }

   @FXML
    private void deleteNote() {
    Platform.runLater(() -> {
        try {
            Note selectedNote = noteListView.getSelectionModel().getSelectedItem();
            
            if (selectedNote == null) {
                System.out.println("No note selected for deletion");
                return; 
            }

            List<Note> notes = noteHandler.readAllNotesFromJson("notes.json");

            boolean noteRemoved = notes.removeIf(note -> note.getTitle().equalsIgnoreCase(selectedNote.getTitle()));

            if (noteRemoved) {
                try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("notes.json"), StandardCharsets.UTF_8))) {
                    Gson gson = new GsonBuilder()
                        .registerTypeAdapter(Note.class, new NoteTypeAdapter())
                        .create();
                    gson.toJson(notes, writer);
                }
                
                noteListView.getItems().remove(selectedNote);
                System.out.println("Note deleted successfully!");


            } else {
                System.out.println("Note not found in the list.");
            }

        } catch (IOException e) {
            System.err.println("An error occurred while deleting the note: " + e.getMessage());
        }
    });
}
}
