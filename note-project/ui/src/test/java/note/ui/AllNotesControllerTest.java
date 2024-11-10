package note.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.access.DataAccessLayer;
import note.core.Note;
import note.core.NoteList;
import note.persistence.NoteHandler;

public class AllNotesControllerTest extends ApplicationTest {

    Note note;
    NoteList noteList;
    NoteHandler noteHandler;
    DataAccessLayer dataAccessLayer = new DataAccessLayer();

    private Button viewNoteButton;
    private Button newNoteButton;
    private TextField searchField;
    private Button searchNoteButton;
    private ListView<Note> noteListView;
    private Button deleteNoteButton;
    private Label allNotesLabel;

    private FxRobot robot = new FxRobot();
    
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/allNotes.fxml"));
        Parent sceneRoot = loader.load();

        if (sceneRoot == null) {
            throw new IOException("FXML file not loaded correctly!");
        }

        Scene scene = new Scene(sceneRoot);
        stage.setScene(scene);
        stage.show();

        AllNotesController controller = loader.getController();
        controller.showAllNotes();

    }

    @BeforeEach
    public void initButtons() {
        viewNoteButton = lookup("#viewNoteButton").query();
        newNoteButton = lookup("#newNoteButton").query();
        searchField = lookup("#searchField").query();
        searchNoteButton = lookup("#searchNoteButton").query();
        noteListView = lookup("#noteListView").query();
        deleteNoteButton = lookup("#deleteNoteButton").query();
        }

        @AfterEach
        public void clearNoteList() {
        Platform.runLater(() -> noteListView.getItems().clear());
        WaitForAsyncUtils.waitForFxEvents();

        // Clear the JSON file as well
        Path jsonFilePath = Paths.get("notes.json");
        try {
            Files.write(jsonFilePath, "[]".getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
        }

        @Test
        public void testShowAllNotes() {
        // Ensure the JavaFX application thread has completed any pending tasks
        WaitForAsyncUtils.waitForFxEvents();
    
        // Clear the note list before adding new notes
        Platform.runLater(() -> {
            noteListView.getItems().clear();
        });
    
        // Wait for the clear operation to complete
        WaitForAsyncUtils.waitForFxEvents();
    
        // Add notes to the list view for testing
        Platform.runLater(() -> {
            noteListView.getItems().addAll(
                new Note("Test Note 1", "This is the first test note"),
                new Note("Test Note 2", "This is the second test note")
            );
        });
    
        // Wait for the add operation to complete
        WaitForAsyncUtils.waitForFxEvents();
    
        // Get the items from the noteListView
        ObservableList<Note> items = noteListView.getItems();
    
        // Check that the list is not empty and contains the correct number of notes
        assertNotNull(items, "The note list should not be null");
        assertEquals(2, items.size(), "Should have 2 notes");
    
        // Verify that the first note has the correct title and content
        assertEquals("Test Note 1", items.get(0).getTitle());
        assertEquals("This is the first test note", items.get(0).getContent());
    
        // Verify that the second note has the correct title and content
        assertEquals("Test Note 2", items.get(1).getTitle());
        assertEquals("This is the second test note", items.get(1).getContent());
    }

    @Test
    public void testSwitchToMainView() throws Exception {
        // Click on new note button
        robot.clickOn(newNoteButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the scene has switched to mainview.fxml
        Parent root = lookup("#mainViewRoot").query();
        assertNotNull(root);
    }

    @Test
    public void testSwitchToViewNote() throws Exception {
        // Add a note to the list view
        Note testNote = new Note("Test Title", "Test Content");
        Platform.runLater(() -> noteListView.getItems().add(testNote));
        WaitForAsyncUtils.waitForFxEvents();

        // Select the note
        Platform.runLater(() -> noteListView.getSelectionModel().select(testNote));
        WaitForAsyncUtils.waitForFxEvents();

        // Click on view note button
        Platform.runLater(() -> robot.clickOn(viewNoteButton));
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that the scene has switched to viewnote.fxml
        Parent root = lookup("#viewNoteRoot").query();
        assertNotNull(root);
    }

    @Test
    public void testDeleteNote() {
        // Add a note to the list view
        Note testNote = new Note("Test Title", "Test Content");
        Platform.runLater(() -> noteListView.getItems().add(testNote));
        WaitForAsyncUtils.waitForFxEvents();
        int originalNumberofItems = noteListView.getItems().size();

        assertTrue(noteListView.getItems().contains(testNote), "The note should be added to the list view");

        // Select the note
        Platform.runLater(() -> noteListView.getSelectionModel().select(testNote));
        WaitForAsyncUtils.waitForFxEvents();

        // Click on delete note button
        robot.clickOn(deleteNoteButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        int currentNumberofItems = noteListView.getItems().size();

        // Verify that the note is deleted from the list view
        assertTrue(!noteListView.getItems().contains(testNote), "The note should be deleted from the list view");
        assertEquals(originalNumberofItems - 1, currentNumberofItems, "The number of notes should be reduced by 1");
    }




    @Test
    public void testDeleteNoteWithNullSelection() {
        // Ensure no note is selected
        Platform.runLater(() -> noteListView.getSelectionModel().clearSelection());
        WaitForAsyncUtils.waitForFxEvents();

        int listSize = noteListView.getItems().size();
        // Click on delete note button
        robot.clickOn(deleteNoteButton);

        // Wait for all JavaFX events to complete
        WaitForAsyncUtils.waitForFxEvents();

        // Verify that no exception is thrown and the list remains unchanged
        int currentNumberofItems = noteListView.getItems().size();
        assertEquals(listSize, currentNumberofItems, "The note list should remain unchanged when no note is selected");
    }

   
        @Test
        public void testSwitchWithNoNoteSelected() throws Exception {
            // Ensure no note is selected
            Platform.runLater(() -> noteListView.getSelectionModel().clearSelection());
            WaitForAsyncUtils.waitForFxEvents();

            // Click on view note button
            Platform.runLater(() -> robot.clickOn(viewNoteButton));
            WaitForAsyncUtils.waitForFxEvents();

            // Verify that the label displays the correct message
            Label allNotesLabel = lookup("#allNotesLabel").query();
            assertEquals("No note selected to view", allNotesLabel.getText(), "The label should indicate no note is selected");
        }

}


