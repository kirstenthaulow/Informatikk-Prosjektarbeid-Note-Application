package note.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;

import note.core.Note;

import com.google.gson.Gson;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import note.core.Note;
import note.persistence.NoteHandler;

public class ViewNoteControllerTest extends ApplicationTest {

    Note note;
    NoteHandler noteHandler = new NoteHandler();

    private TextArea viewNoteArea;
    private Button showAllNotesButton;
    private Label savedNoteLabel;
    private Button saveEditButton;
    private Button writeNewNoteButton;
    private Label noteTitleLabel;

    private FxRobot robot = new FxRobot();

    /**
     * Starts the JavaFX application for testing.
     *
     * @param stage the primary stage for this application
     * @throws IOException if the FXML file is not loaded correctly
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/viewNote.fxml"));
        Parent sceneRoot = loader.load();

        if (sceneRoot == null) {
            throw new IOException("FXML file not loaded correctly!");
        }

        Scene scene = new Scene(sceneRoot);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Initializes the buttons and other UI components before each test.
     */
    @BeforeEach
    public void initButtons() {
        viewNoteArea = lookup("#viewNoteArea").query();
        showAllNotesButton = lookup("#showAllNotesButton").query();
        savedNoteLabel = lookup("#savedNoteLabel").query();
        saveEditButton = lookup("#saveEditButton").query();
        writeNewNoteButton = lookup("#writeNewNoteButton").query();
    }

    /**
     * Tests the switch to the main view when the write new note button is clicked.
     *
     * @throws Exception if an error occurs during the test
     */
    @Test
    public void testSwitchToMainView() throws Exception {
        // Click on new note button
        robot.clickOn(writeNewNoteButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the scene has switched to mainview.fxml
        Parent root = lookup("#mainViewRoot").query();
        assertNotNull(root);
    }

    /**
     * Tests the switch to the all notes view when the show all notes button is
     * clicked.
     *
     * @throws Exception if an error occurs during the test
     */
    @Test
    public void testSwitchToAllNotes() throws Exception {
        // Click on all notes button
        robot.clickOn(showAllNotesButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the scene has switched to allNotes.fxml
        Parent root = lookup("#allNotesRoot").query();
        assertNotNull(root);
    }

    @Test
    public void testSaveEdit() {
        Platform.runLater(() -> {
            noteTitleLabel.setText("Testnotat");
            viewNoteArea.setText("Testnotat innhold");
        });

        WaitForAsyncUtils.waitForFxEvents();

        assertEquals("Testnotat innhold", viewNoteArea.getText());
    }
    
    /**
     * Tests the save edit button functionality.
     */
    @Test
    public void testSaveEditButton() {
        // Simulate user editing the note

        Platform.runLater(() -> {
            viewNoteArea.setText("Edited note content");
            saveEditButton.fire();
        });

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the save message is displayed
        assertEquals("Your edit is saved", savedNoteLabel.getText());
        assertEquals("Edited note content", viewNoteArea.getText());
        assertEquals("Testnotat", noteTitleLabel.getText());
    }

    /**
     * Tests the write new note button functionality.
     */
    @Test
    public void testWriteNewNoteButton() {
        // Click on write new note button
        robot.clickOn(writeNewNoteButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the scene has switched to mainview.fxml
        Parent root = lookup("#mainViewRoot").query();
        assertNotNull(root);
    }
}
