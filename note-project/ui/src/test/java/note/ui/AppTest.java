package note.ui;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxAssert;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.control.LabeledMatchers;
import org.testfx.matcher.control.ListViewMatchers;
import org.testfx.util.WaitForAsyncUtils;

public class AppTest extends ApplicationTest {

    private TextField titleArea;
    private TextArea noteArea;
    private Label savedNoteLabel;
    private ListView<String> noteListView;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the main view (mainView.fxml)
        System.out.println("Loading main view...");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/mainView.fxml"));
        Parent root = loader.load();
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Notatapp");
        primaryStage.show();

        // Initialize UI components from the mainView.fxml
        titleArea = lookup("#titleArea").query();
        if (titleArea != null) {
            System.out.println("Title TextField found successfully.");
        } else {
            System.out.println("Title TextField not found.");
        }

        noteArea = lookup("#noteArea").query();
        savedNoteLabel = lookup("#savedNoteLabel").query();
    }

    @Test
    public void SaveNotesAndSwitchToAllNotesView() throws Exception {
        // Wait for any pending JavaFX events
        WaitForAsyncUtils.waitForFxEvents();

        // Simulate typing and saving the first note
        if (titleArea != null) {
            clickOn(titleArea).write("Test Title 1");
        } else {
            System.out.println("Failed to find titleArea before writing.");
        }

        if (noteArea != null) {
            clickOn(noteArea).write("This is the first test note");
        } else {
            System.out.println("Failed to find noteArea before writing.");
        }

        clickOn("#saveNote");

        // Verify the label shows "saved"
        FxAssert.verifyThat(savedNoteLabel, LabeledMatchers.hasText("Your new note is saved"));
        System.out.println("Note saved successfully.");

        // Simulate clicking on the "Show All Notes" button to switch scenes
        clickOn("#allNotes");

        // Wait for the scene to switch
        WaitForAsyncUtils.waitForFxEvents();

        // Check if the scene is loaded and contains the ListView
        Platform.runLater(() -> {
            try {
                System.out.println("Loading All Notes view...");

                // Load the "All Notes" scene
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/allNotes.fxml"));
                Parent allNotesRoot = loader.load();

                // Check if the scene is loaded
                if (allNotesRoot != null) {
                    System.out.println("All Notes scene loaded successfully.");
                } else {
                    System.out.println("Failed to load All Notes scene.");
                }

                // Set the new scene
                Stage stage = (Stage) titleArea.getScene().getWindow();
                stage.setScene(new Scene(allNotesRoot));
                stage.show();

                // Check if the controller was loaded and the ListView initialized
                NoteAppController controller = loader.getController();
                if (controller != null) {
                    System.out.println("Controller loaded successfully.");
                } else {
                    System.out.println("Failed to load the controller.");
                }

                // Now check if the ListView is initialized and contains data
                noteListView = lookup("#noteListView").query();
                if (noteListView != null) {
                    System.out.println("ListView found in the scene.");
                } else {
                    System.out.println("ListView not found in the scene.");
                }

                // Verify the ListView contains the saved notes
                ObservableList<String> expectedNotes = FXCollections.observableArrayList("Test Title 6");
                FxAssert.verifyThat(noteListView, ListViewMatchers.hasItems(expectedNotes.size()));
                FxAssert.verifyThat(noteListView, ListViewMatchers.hasListCell("Test Title 1"));

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Wait for the JavaFX thread to finish the UI updates
        WaitForAsyncUtils.waitForFxEvents();
    }


}
