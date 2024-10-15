package note.ui;

import org.junit.jupiter.api.Test;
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
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;


public class MainViewControllerTest extends ApplicationTest{


    private Button saveNoteButton;
    private TextArea noteArea;
    private Button allNotesButton;
    private Label savedNoteLabel;
    private TextField titleField;

    private FxRobot robot = new FxRobot();

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("mainView.fxml"));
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
        saveNoteButton = lookup("#saveNoteButton").query();
        noteArea = lookup("#noteArea").query();
        allNotesButton = lookup("#allNotesButton").query();
        savedNoteLabel = lookup("#savedNoteLabel").query();
        titleField = lookup("#titleField").query();
    }

    @Test
    public void testSaveButton(){
        // Sjekk at UI-komponenter eksisterer

        assertNotNull(titleField);
        assertNotNull(noteArea);
        assertNotNull(saveNoteButton);
        assertNotNull(allNotesButton);
        assertNotNull(savedNoteLabel);
        
        // Simuler brukerinndata
        robot.clickOn(titleField).write("Test Title");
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
}
