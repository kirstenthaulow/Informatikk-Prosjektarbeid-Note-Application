package note.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;


import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.access.DataAccessLayer;
import note.core.Note;

public class MainViewControllerTest extends ApplicationTest {

    private Button saveNoteButton;
    private TextArea noteArea;
    private Button allNotesButton;
    private Label savedNoteLabel;
    private TextField titleField;

    private FxRobot robot = new FxRobot();

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("mainview.fxml"));
        Parent root = fxmlLoader.load();

        if (root == null) {
            throw new IOException("FXML file not loaded correctly!");
        }

        MainViewController controller = fxmlLoader.getController();
        DataAccessLayer dataAccessLayer = new DataAccessLayer();
        controller.setDataAccessLayer(dataAccessLayer);

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @BeforeEach
    public void initButtons() {
        noteArea = lookup("#noteArea").query();
        titleField = lookup("#titleField").query();
        savedNoteLabel = lookup("#savedNoteLabel").query();
        saveNoteButton = lookup("#saveNoteButton").query();
        allNotesButton = lookup("#allNotesButton").query();
    }

    @AfterEach
    public void clearData() {
        DataAccessLayer dal = new DataAccessLayer();
        for (Note note : dal.getAllNotes()) {
            dal.deleteNoteByTitle(note.getTitle());
        }
    }

    /**
     * Tests the save button functionality.
     * Verifies that UI components exist, simulates user input,
     * clicks the save button, waits for JavaFX events to complete,
     * and checks that the save message is displayed.
     */
    @Test
    public void testSaveButton() {
        // Check that UI components exist
        assertNotNull(titleField);
        assertNotNull(noteArea);
        assertNotNull(saveNoteButton);
        assertNotNull(allNotesButton);
        assertNotNull(savedNoteLabel);

        // Simulate user input
        robot.clickOn(titleField).write("Unique test Title");
        robot.clickOn(noteArea).write("This is a test note");

        // Click on save button
        robot.clickOn(saveNoteButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the save message is displayed
        assertEquals("Your new note has been saved", savedNoteLabel.getText());
    }

    @Test
    public void testSaveNoteWithDuplicateTitle() {
        // Opprett et notat med samme tittel for å skape en konflikt
        Note conflictNote = new Note("Conflict Title", "Existing content");
        DataAccessLayer dal = new DataAccessLayer();
        dal.addNote(conflictNote);
    
        // Simuler brukerinput som vil skape en konflikt
        Platform.runLater(() -> {
            titleField.setText("Conflict Title");
            noteArea.setText("This note will conflict");
            saveNoteButton.fire();
        });
    
        WaitForAsyncUtils.waitForFxEvents();
    
        // Verifiser at konflikten er fanget opp
        assertEquals("Note with this title already exists.", savedNoteLabel.getText());
    }

    /**
     * Tests the functionality of switching to the "All Notes" view.
     * Simulates a click on the "All Notes" button, waits for JavaFX events to
     * complete,
     * and verifies that the scene has switched to the "allNotes.fxml" view.
     *
     * @throws Exception if any error occurs during the test execution
     */
    @Test
    public void testSwitchToAllNotes() throws Exception {
        // Click on all notes button
        robot.clickOn(allNotesButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the scene has switched to allNotes.fxml
        Parent root = lookup("#allNotesRoot").query();
        assertNotNull(root);
    }
}