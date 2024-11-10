package note.ui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.core.Note;
import note.access.dataAccessLayer;

/**
 * The MainViewController class is responsible for handling user interactions
 * with the main view of the note application. It manages the creation and
 * saving
 * of notes, as well as switching to the "All Notes" view.
 */
public class MainViewController {

    private Note note;
    private dataAccessLayer dataAccessLayer;

    @FXML
    private Button saveNoteButton;

    @FXML
    private TextArea noteArea;

    @FXML
    private Button allNotesButton;

    @FXML
    private Label savedNoteLabel;

    @FXML
    private TextField titleField;

    /**
     * Initializes the controller class. This method is automatically called
     * after the FXML file has been loaded. It sets up the NoteHandler and
     * prints a message to the console indicating that the controller has been
     * initialized.
     */
    @FXML
    public void initialize() {
        dataAccessLayer = new dataAccessLayer();
        System.out.println("Controller initialized with dataAccessLayer");
    }

    /**
     * Saves the text from the title field and note area into a new note object.
     * The note is then written to a JSON file and a confirmation message is
     * displayed.
     * If an error occurs during the save process, an error message is printed to
     * the console.
     *
     * @throws IOException if an error occurs while writing the note to the JSON
     *                     file.
     */
    @FXML
    private void saveText() {
        // Create a new note object
        this.note = new Note(titleField.getText(), noteArea.getText());
        // Save the note to the JSON file and update the display label
        String result = dataAccessLayer.addNote(note);
        if ("CREATED".equals(result)) {
            savedNoteLabel.setText("Your new note has been saved");
        } else if ("CONFLICT".equals(result)) {
            savedNoteLabel.setText("Note with this title already exists.");
        } else {
            savedNoteLabel.setText("Failed to save note");
        }
    }

    /**
     * Handles the action event to switch the view to the "All Notes" scene.
     * This method loads the FXML file for the "All Notes" view, sets the new scene
     * on the current stage, and then displays it. It also retrieves the controller
     * for the new scene and calls the method to display all notes.
     *
     * @param event The action event triggered by the user.
     * @throws Exception If there is an error during loading the FXML file or
     *                   setting the scene.
     */
    @FXML
    private void switchToAllNotes(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/allNotes.fxml"));
        Parent sceneRoot = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(sceneRoot);

        stage.setScene(scene);

        stage.show();

        AllNotesController controller = loader.getController();
        controller.showAllNotes();

    }

}
