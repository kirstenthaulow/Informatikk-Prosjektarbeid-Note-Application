package note.ui;

import java.util.List;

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
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.core.Note;
import note.access.dataAccessLayer;

public class AllNotesController {
    
    private dataAccessLayer dataAccessLayer;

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
    private Label allNotesLabel;


    @FXML
    public void initialize() {
        dataAccessLayer = new dataAccessLayer();
        System.out.println("Controller initialized with dataAccesLayer");
        showAllNotes();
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
        
        if (selectedNote == null) {
            allNotesLabel.setText("No note selected to view");
            return;
        }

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
                List<Note> notes = dataAccessLayer.getAllNotes(); 
                if (notes != null) {
                    ObservableList<Note> noteList = FXCollections.observableArrayList(notes);
                    noteListView.setItems(noteList);
                    System.out.println("Notes fetched from REST API: " + noteList);
                } else {
                    System.err.println("Failed to fetch notes from REST API");
                }
            } catch (Exception e) {
                System.err.println("An error occurred while fetching notes: " + e.getMessage());
            }
        });
    }



    @FXML
    private void filterNotes() {
        try {
            String searchText = searchField.getText().toLowerCase();
            List<Note> notes = dataAccessLayer.getAllNotes();
            if (notes != null) {
                ObservableList<Note> filteredNotes = FXCollections.observableArrayList();

                for (Note note : notes) {
                    if (note.getTitle().toLowerCase().contains(searchText) || 
                        note.getContent().toLowerCase().contains(searchText)) {
                        filteredNotes.add(note);
                    }
                }

                noteListView.setItems(filteredNotes);
            } else {
                System.err.println("Failed to fetch notes for filtering");
            }
        } catch (Exception e) {
            System.err.println("An error occurred while filtering notes: " + e.getMessage());
        }
    }


    @FXML
    private void deleteNote() {
        Platform.runLater(() -> {
            try {
                Note selectedNote = noteListView.getSelectionModel().getSelectedItem();
                
                if (selectedNote == null) {
                    allNotesLabel.setText("No note selected");
                    return;
                }

                if (dataAccessLayer.deleteNoteByTitle(selectedNote.getTitle())) {
                    noteListView.getItems().remove(selectedNote);
                    allNotesLabel.setText("Note deleted");
                } else {
                    allNotesLabel.setText("Failed to delete note");
                }
            } catch (Exception e) {
                System.err.println("An error occurred while deleting the note: " + e.getMessage());
            }
        });
    }
}
