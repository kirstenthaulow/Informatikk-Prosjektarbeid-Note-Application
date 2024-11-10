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
import note.access.DataAccessLayer;
import note.core.Note;

public class MainViewController {
    
    private Note note;
    private DataAccessLayer dataAccessLayer;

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
        dataAccessLayer = new DataAccessLayer();
        System.out.println("Controller initialized with DataAccessLayer");
    }

    public void setDataAccessLayer(DataAccessLayer dataAccessLayer) {
        this.dataAccessLayer = dataAccessLayer;
    }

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


