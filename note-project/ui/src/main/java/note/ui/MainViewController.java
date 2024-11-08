package note.ui;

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




    @FXML
    public void initialize() {
        dataAccessLayer = new dataAccessLayer();
        System.out.println("Controller initialized with dataAccessLayer");
    }

    @FXML
    private void saveText() {
        // Create a new note object
        this.note = new Note(titleField.getText(), noteArea.getText());

        // Save the note to the JSON file and update the display label
        String result = dataAccessLayer.addNote(note);
        if ("CREATED".equals(result)) {
            savedNoteLabel.setText("Your new note is saved via REST API");
            System.out.println("Your note has been saved via REST API");
        } else if ("CONFLICT".equals(result)) {
            savedNoteLabel.setText("Note with this title already exists.");
            System.out.println("Note with this title already exists.");
        } else {
            System.err.println("An error occurred while saving note");
            savedNoteLabel.setText("Failed to save note");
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


