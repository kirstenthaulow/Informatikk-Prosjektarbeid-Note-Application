package note.ui;

import java.io.IOException;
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
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.core.Note;
import note.persistence.NoteHandler;

/**
 * Controller for managing all notes in the application.
 * Handles UI interactions for viewing, creating, searching, filtering, and
 * deleting notes.
 */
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

    /**
     * Initializes the controller by creating a new instance of NoteHandler.
     * This method is automatically called after the FXML file has been loaded.
     * It also prints a message to the console indicating that the controller has
     * been initialized.
     */
    @FXML
    public void initialize() {
        noteHandler = new NoteHandler();
        System.out.println("Controller init");
    }

    /**
     * Handles the action event to switch the current view to the main view.
     *
     * @param event the action event triggered by the user
     * @throws Exception if there is an issue loading the main view FXML file
     */
    @FXML
    private void switchToMainView(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/mainview.fxml"));
        Parent sceneRoot = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(sceneRoot);

        stage.setScene(scene);

        stage.show();
    }

    /**
     * Handles the action of switching to the view note scene.
     * This method is triggered by an event, typically a user action such as
     * clicking a button.
     *
     * @param event The action event that triggered this method.
     * @throws Exception If there is an issue loading the FXML file or setting the
     *                   scene.
     */
    @FXML
    private void switchToViewNote(ActionEvent event) throws Exception {
        Note selectedNote = noteListView.getSelectionModel().getSelectedItem();

        if (selectedNote == null) {
            System.out.println("No note selected to view");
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

    /**
     * Fetches all notes from a JSON file and displays them in the note list view.
     * This method runs on the JavaFX Application Thread using Platform.runLater.
     * <p>
     * The method performs the following steps:
     * 1. Reads all notes from the "notes.json" file using the noteHandler.
     * 2. Converts the list of notes into an ObservableList.
     * 3. Sets the ObservableList to the noteListView to display the notes.
     * </p>
     * If an error occurs during the reading of notes, it is caught and an error
     * message is printed to the standard error stream.
     * 
     * @throws Exception if an error occurs while reading notes from the JSON file.
     */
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

    /**
     * Filters the notes based on the text entered in the search field.
     * <p>
     * This method retrieves the text from the search field, converts it to
     * lowercase,
     * and filters the list of notes by checking if the note's title or content
     * contains
     * the search text. The filtered notes are then displayed in the note list view.
     * </p>
     * 
     * @throws IOException if an error occurs while reading notes from the JSON
     *                     file.
     */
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

    /**
     * Deletes the selected note from the list and the JSON file.
     * 
     * This method is triggered by a UI event and runs on the JavaFX application
     * thread.
     * It retrieves the selected note from the ListView, deletes it from the JSON
     * file,
     * and removes it from the ListView. If no note is selected, it prints a message
     * to the console.
     * 
     * If an IOException occurs during the deletion process, an error message is
     * printed to the console.
     * 
     * @implNote This method uses {@link Platform#runLater(Runnable)} to ensure that
     *           the UI updates
     *           are performed on the JavaFX application thread.
     */
    @FXML
    private void deleteNote() {
        Platform.runLater(() -> {
            try {
                Note selectedNote = noteListView.getSelectionModel().getSelectedItem();

                if (selectedNote == null) {
                    System.out.println("No note selected for deletion");
                    return;
                }

                noteHandler.deleteNoteFromJson(selectedNote.getTitle(), "notes.json");
                noteListView.getItems().remove(selectedNote);

            } catch (IOException e) {
                System.err.println("An error occurred while deleting the note: " + e.getMessage());
            }
        });
    }
}
