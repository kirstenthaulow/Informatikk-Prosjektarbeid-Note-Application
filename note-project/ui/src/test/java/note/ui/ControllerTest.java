package note.ui;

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
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;
import note.core.NoteList;




public class ControllerTest extends ApplicationTest {

    private TextArea noteArea;
    private TextField titleArea;
    private Button saveNoteButton;
    private Button allNotesButton;
    private Label savedNoteLabel;
    
    private Button viewNoteButton;
    private Button newNoteButton;
    private Button searchNoteButton;
    private ListView<Note> noteListView;

    private Button writeNewNoteButton;
    private TextArea viewNoteArea;
    private Button showAllNotesButton;
    private Label noteTitleLabel;
    

    private NoteHandler notehandler;
    private Note note;
    private NoteList notelist;
    private TextField searchField;
    private FxRobot robot = new FxRobot();

    // @BeforeAll
    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("mainview.fxml"));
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
        noteArea = lookup("#noteArea").query();
        titleArea = lookup("#titleArea").query();
        savedNoteLabel = lookup("#savedNoteLabel").query();
        saveNoteButton = lookup("#saveNote").query();
        allNotesButton = lookup("#allNotes").query();
        
    }

    @Test
    public void testSaveButton(){
        // Sjekk at UI-komponenter eksisterer

        assertNotNull(titleArea);
        assertNotNull(noteArea);
        assertNotNull(saveNoteButton);
        assertNotNull(allNotesButton);
        assertNotNull(savedNoteLabel);
        
        // Simuler brukerinndata
        robot.clickOn(titleArea).write("Test Title");
        robot.clickOn(noteArea).write("This is a test note");

        // Klikk på lagre-knappen
        robot.clickOn(saveNoteButton);

        // Vent på at alle JavaFX-hendelser fullføres
        WaitForAsyncUtils.waitForFxEvents();

        // Verifiser at lagremeldingen vises
        assertEquals("Your new note is saved", savedNoteLabel.getText());
    }

    @Test
    public void testShowAllNotes() {
        // Simulate clicking the switch scene button
        robot.clickOn(allNotesButton);

        viewNoteButton = lookup("#viewNoteButton").query();
        newNoteButton = lookup("#newNoteButton").query();
        searchField = lookup("#searchField").query();
        searchNoteButton = lookup("#searchNoteButton").query();
        noteListView = lookup("#noteListView").query();

        assertNotNull(viewNoteButton);
        assertNotNull(newNoteButton);
        assertNotNull(searchField);
        assertNotNull(searchNoteButton);
        assertNotNull(noteListView);


        // Ensure that notes are loaded into the list view
        Platform.runLater(() -> {
            assertNotNull(noteListView.getItems());
            
        });

        robot.clickOn(newNoteButton);

       
            assertNotNull(titleArea);
            assertNotNull(noteArea);
            assertNotNull(saveNoteButton);
            assertNotNull(allNotesButton);
            assertNotNull(savedNoteLabel);  
        
    }
    
    /**
     * The method tests clicking on an element in ListView
     * and then view note, and switching to scene 3
     */
    @Test
    public void testViewNote() {

        robot.clickOn(allNotesButton);
    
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
