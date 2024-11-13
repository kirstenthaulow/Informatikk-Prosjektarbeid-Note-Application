package note.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import note.access.DataAccessLayer;
import note.core.Note;
import note.core.NoteList;
import note.persistence.NoteHandler;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class AllNotesControllerTest extends ApplicationTest {

    Note note;
    NoteList noteList;
    NoteHandler noteHandler;
    DataAccessLayer dataAccessLayer = new DataAccessLayer();

    private Button viewNoteButton;
    private Button newNoteButton;
    private ListView<Note> noteListView;
    private Button deleteNoteButton;
    private Label allNotesLabel;
    private Button searchNoteButton;
    private TextField searchField;

    private FxRobot robot = new FxRobot();

    DataAccessLayer spyDataAccessLayer = spy(dataAccessLayer);

    /**
     * Sets up the stage and loads the FXML file for the test.
     *
     * @param stage the primary stage for this application
     * @throws IOException if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/allNotes.fxml"));
        Parent sceneRoot = loader.load();

        AllNotesController controller = loader.getController();
        controller.setDataAccessLayer(spyDataAccessLayer);

        Scene scene = new Scene(sceneRoot);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Initializes the buttons and other UI components before each test.
     */
    @BeforeEach
    public void initButtons() {
        viewNoteButton = lookup("#viewNoteButton").query();
        newNoteButton = lookup("#newNoteButton").query();
        noteListView = lookup("#noteListView").query();
        deleteNoteButton = lookup("#deleteNoteButton").query();
        allNotesLabel = lookup("#allNotesLabel").query();
        searchNoteButton = lookup("#searchNoteButton").query();
        searchField = lookup("#searchField").query();
    }

    /**
     * Clears the note list and the JSON file after each test.
     */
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

    /**
     * Tests the showAllNotes method to ensure it displays all notes correctly.
     */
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
                    new Note("Test Note 2", "This is the second test note"));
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

    /**
     * Tests the switch to the main view when the new note button is clicked.
     *
     * @throws Exception if an error occurs during the test
     */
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

    /**
     * Tests the switch to the view note scene when a note is selected and the view
     * note button is clicked.
     *
     * @throws Exception if an error occurs during the test
     */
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

    /**
     * Tests the deletion of a note when no note is selected.
     */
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

    /**
     * Tests the deletion of a note from the ListView.
     * Steps:
     * 1. Create and add a test note.
     * 2. Verify the note is present.
     * 3. Mock successful deletion.
     * 4. Select and delete the note.
     * 5. Verify the note is removed and label is updated.
     */
    @Test
    public void testDeleteNote() {
        // Create a test note
        Note testNote = new Note("Delete Test", "Test Content");

        // Add note to list view
        Platform.runLater(() -> noteListView.getItems().add(testNote));
        WaitForAsyncUtils.waitForFxEvents();

        int originalSize = noteListView.getItems().size();
        assertTrue(noteListView.getItems().contains(testNote), "The note should be present in the list");

        // Mock successful deletion
        when(spyDataAccessLayer.deleteNoteByTitle(testNote.getTitle())).thenReturn(true);

        // Select and delete the note
        Platform.runLater(() -> noteListView.getSelectionModel().select(testNote));
        WaitForAsyncUtils.waitForFxEvents();
        robot.clickOn(deleteNoteButton);
        WaitForAsyncUtils.waitForFxEvents();

        // Verify the note is removed and label is updated
        int newSize = noteListView.getItems().size();
        assertEquals(originalSize - 1, newSize, "The note should be removed from the list");
        assertFalse(noteListView.getItems().contains(testNote), "The note should no longer be in the list");
        assertEquals("Note deleted", allNotesLabel.getText(), "The label should indicate the note was deleted");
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
        assertEquals("No note selected to view", allNotesLabel.getText(),
                "The label should indicate no note is selected");
    }

    /**
     * Tests the filtering of a single note.
     */
    @Test
    public void testFilterSingleNote() {
        // Create test notes
        Note filterNote = new Note("UniqueTitle1", "FilterSingleNote");
        Note hideNote = new Note("UniqueTitle2", "DoNotShow");
        
        // Add notes via REST API, via dataAccessLayer
        String result1 = dataAccessLayer.addNote(filterNote);
        String result2 = dataAccessLayer.addNote(hideNote);
        
        // Ensure that all notes have been created successfully before filtering
        assertEquals("CREATED", result1);
        assertEquals("CREATED", result2);

        // Perform search action in the UI
        clickOn(searchField);
        write("FilterSingleNote");
        clickOn(searchNoteButton);

        // Ensure that the method filters out all the notes
        assertEquals(1, noteListView.getItems().size());

        // Ensure that the method filters out the correct notes by matching titles
        assertTrue(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(filterNote.getTitle())), "filterNote should be present after filtering");
        assertFalse(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(hideNote.getTitle())), "hideNote should not be present after filtering");
    }

    /**
     * Tests the filtering of a multiple notes by both title and content.
     */
    @Test
    public void testFilterContentAndTitle() {
        // Create test notes
        Note filterNote1 = new Note("UniqueTitle6", "FilterMultipleNotes12345");
        Note filterNote2 = new Note("FilterMultipleNotes67890", "TestContent");
        Note hideNote1 = new Note("UniqueTitle8","DoNotShow");
        Note hideNote2 = new Note("UniqueTitle9","DoNotShow");
        
        // Add notes via REST API, via dataAccessLayer
        String result1 = dataAccessLayer.addNote(filterNote1);
        String result2 = dataAccessLayer.addNote(filterNote2);
        String result3 = dataAccessLayer.addNote(hideNote1);
        String result4 = dataAccessLayer.addNote(hideNote2);

        // Ensure that all notes have been created successfully before filtering
        assertEquals("CREATED", result1);
        assertEquals("CREATED", result2);
        assertEquals("CREATED", result3);
        assertEquals("CREATED", result4);

        // Perform search action in the UI
        clickOn(searchField);
        write("FilterMultipleNotes");
        clickOn(searchNoteButton);

        // Ensure that the method filters out all the notes
        assertEquals(2, noteListView.getItems().size());

        // Ensure that the method filters out the correct notes by matching titles
        assertTrue(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(filterNote1.getTitle())), "filterNote1 should be present after filtering");
        assertTrue(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(filterNote2.getTitle())), "filterNote2 should be present after filtering");
        assertFalse(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(hideNote1.getTitle())), "hideNote1 should not be present after filtering");
        assertFalse(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(hideNote2.getTitle())), "hideNote2 should not be present after filtering");
    }
    
    /**
     * Tests the filtering and makes sure it updates properly.
     */
    @Test
    public void testFilterCorrectly() {
        // Create test notes
        Note hideNote1 = new Note("UniqueTitle10", "FilterNothing");
        Note hideNote2 = new Note("UniqueTitle11", "FilterNote");
        Note hideNote3 = new Note("UniqueTitle12", "Filter Notes");
        Note hideNote4 = new Note("UniqueTitle13", "");
        
        // Add notes via REST API, via dataAccessLayer
        String result1 = dataAccessLayer.addNote(hideNote1);
        String result2 = dataAccessLayer.addNote(hideNote2);
        String result3 = dataAccessLayer.addNote(hideNote3);
        String result4 = dataAccessLayer.addNote(hideNote4);
        
        // Ensure that all notes have been created successfully before filtering
        assertEquals("CREATED", result1);
        assertEquals("CREATED", result2);
        assertEquals("CREATED", result3);
        assertEquals("CREATED", result4);

        // Perform search action in the UI
        clickOn(searchField);
        write("FilterNotes");
        clickOn(searchNoteButton);

        // Ensure that the method filters out all the notes
        assertEquals(0, noteListView.getItems().size());

        // Ensure that the method filters out the correct notes by matching titles
        assertFalse(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(hideNote1.getTitle())), "hideNote1 should not be present after filtering");
        assertFalse(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(hideNote2.getTitle())), "hideNote2 should not be present after filtering");
        assertFalse(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(hideNote3.getTitle())), "hideNote3 should not be present after filtering");
        assertFalse(noteListView.getItems().stream().anyMatch(note -> note.getTitle().equals(hideNote4.getTitle())), "hideNote4 should not be present after filtering");

    }

}
