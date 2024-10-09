package note.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import note.ui.NoteAppController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.control.LabeledMatchers;

/**
 * TestFX App test
 */
public class AppTest extends ApplicationTest {
    private Stage primaryStage;  // Keep a reference to the Stage

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;  // Store the Stage reference
        App app = new App();
        app.start(stage);  // Launch the JavaFX application
    }

    @Test
    public void testAppLaunches() {
        // Test if the stage is not null
        assertNotNull(primaryStage);
    }

    @Test
    public void testPrimaryStageTitle() {
        // Verify that the primary stage title is set correctly
        assertEquals("Notatapp", primaryStage.getTitle());
    }
    
}
