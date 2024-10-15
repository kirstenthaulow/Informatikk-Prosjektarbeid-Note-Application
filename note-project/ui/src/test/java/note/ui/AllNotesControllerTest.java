package note.ui;

import org.junit.jupiter.api.BeforeEach;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import note.core.Note;
import note.persistence.NoteHandler;

import org.junit.jupiter.api.Test;
import org.testfx.api.FxAssert;
import org.testfx.matcher.control.LabeledMatchers;
import org.testfx.matcher.control.ListViewMatchers;
import org.testfx.util.WaitForAsyncUtils;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import note.core.Note;
import note.persistence.NoteHandler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;
import note.core.NoteList;

public class AllNotesControllerTest extends ApplicationTest {

    private NoteHandler noteHandler;

    private Button viewNoteButton;
    private Button newNoteButton;
    private TextField searchField;
    private Button searchNoteButton;
    private ListView<Note> noteListView;
    private TextArea viewNoteArea;

    private FxRobot robot = new FxRobot();

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("allNotes.fxml"));
        Parent root = fxmlLoader.load();

        if (root == null) {
            throw new IOException("FXML file not loaded correctly!");
        }

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }
    
    @BeforeEach
    public void initButtons() {
        viewNoteButton = lookup("#viewNoteButton").query();
        newNoteButton = lookup("#newNoteButton").query();
        searchField = lookup("#searchField").query();
        searchNoteButton = lookup("#searchNoteButton").query();
        noteListView = lookup("#noteListView").query();
        
    }

    
        /**
     * The method tests clicking on an element in ListView
     * and then view note, and switching to scene 3
     */
    @Test
    public void testViewNote() {
    
        noteListView = lookup("#noteListView").query();
        viewNoteButton = lookup("#viewNoteButton").query();
    
        assertNotNull(noteListView);
        assertNotNull(viewNoteButton);
    
        Platform.runLater(() -> {
            ObservableList<Note> items = noteListView.getItems();
            assertFalse(items.isEmpty(), "Note list should not be empty.");
    
            int lastIndex = items.size() - 1;
            noteListView.getSelectionModel().select(lastIndex);
        });
    
        WaitForAsyncUtils.waitForFxEvents();
    
        robot.clickOn(viewNoteButton);
    
        WaitForAsyncUtils.waitForFxEvents();
    
        viewNoteArea = lookup("#viewNoteArea").query();
        assertNotNull(viewNoteArea);
    
        Platform.runLater(() -> {
            Note selectedNote = noteListView.getSelectionModel().getSelectedItem();
            assertNotNull(selectedNote);
            assertEquals(selectedNote.getContent(), viewNoteArea.getText());
        });
    }


}
