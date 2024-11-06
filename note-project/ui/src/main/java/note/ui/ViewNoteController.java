package note.ui;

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
import note.access.dataAccessLayer;

public class ViewNoteController {
    

    Note note;
    private dataAccessLayer dataAccessLayer = new dataAccessLayer();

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
            noteTitleLabel.setText(selectedNote.getTitle());
            viewNoteArea.setText(selectedNote.getContent());
        });
    }

    @FXML
    private void editText() {
        this.note = new Note(noteTitleLabel.getText(), viewNoteArea.getText());

        try {
            if (dataAccessLayer.updateNote(noteTitleLabel.getText(), note)) {
                savedNoteLabel.setText("Your edit is saved via REST API");
                System.out.println("Your note has been saved via REST API");
            } else {
                System.err.println("Failed to save the edited note");
                savedNoteLabel.setText("Failed to save edit");
            }
        } catch (Exception e) {
            System.err.println("An error occurred while saving the edited note: " + e.getMessage());
        }
    }
}
