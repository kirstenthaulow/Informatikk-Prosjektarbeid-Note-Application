package note.ui;

import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import note.core.Note;
import note.persistence.NoteHandler;

/**
 * Controller class for the view note UI.
 * Handles user interactions and updates the UI accordingly.
 */
public class ViewNoteController {

    Note note;
    NoteHandler noteHandler = new NoteHandler();

    @FXML
    private TextArea viewNoteArea;

    @FXML
    private Button showAllNotesButton;

    @FXML
    private Label savedNoteLabel;

    @FXML
    private Label noteTitleLabel;

    /**
     * Handles the action event to switch the current view to the main view.
     * This method loads the "mainview.fxml" file, sets the new scene, and displays
     * it.
     * 
     * @param event the action event triggered by the user interaction
     * @throws Exception If there is an error during loading the FXML file or
     *                   setting the scene.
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
     * Handles the action event to switch the current view to the "All Notes" view.
     * This method loads the "allNotes.fxml" file, sets the new scene, and displays
     * it.
     * It also retrieves the controller for the new scene and calls the
     * `showAllNotes` method.
     *
     * @param event The action event triggered by the user interaction.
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

        AllNotesController controller = loader.getController(); // Få tak i kontrolleren for den nye scenen
        controller.showAllNotes();

    }

    /**
     * Updates the UI to display the selected note's title and content.
     * This method is executed on the JavaFX Application Thread.
     *
     * @param selectedNote the note to be displayed
     */
    @FXML
    protected void showSelectedNote(Note selectedNote) {
        Platform.runLater(() -> {
            noteTitleLabel.setText(selectedNote.getTitle());
            viewNoteArea.setText(selectedNote.getContent());
        });
    }

    /**
     * Handles the editing of the note text.
     * <p>
     * This method creates a new Note object with the current title and text from
     * the UI,
     * saves the note to a JSON file, and updates the display label to indicate that
     * the
     * note has been saved. If an error occurs during the save process, an error
     * message
     * is printed to the console.
     * </p>
     * 
     * @throws IOException if an error occurs while saving the note to the JSON
     *                     file.
     */
    @FXML
    private void editText() {
        // Create a new note object
        this.note = new Note(noteTitleLabel.getText(), viewNoteArea.getText());

        // Save the note to the JSON file and update the display label
        try {
            System.out.println("editText()-----------------------");
            noteHandler.writeToJson(note, "notes.json");
            savedNoteLabel.setText("Your edit is saved");
            System.out.println("Your note has been saved to notes.json");
        } catch (IOException e) {
            System.err.println("An error occurred while saving note: " + e.getMessage());
        }
    }
}
