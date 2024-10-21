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

    
    @FXML
    protected void showSelectedNote(Note selectedNote) {
        Platform.runLater(() -> {
            if (selectedNote == null) {
                savedNoteLabel.setText("No note selected");
                return;
            }

            noteTitleLabel.setText(selectedNote.getTitle());
            viewNoteArea.setText(selectedNote.getContent());
        });
    }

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
