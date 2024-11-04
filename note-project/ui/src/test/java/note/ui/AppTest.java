package note.ui;

import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import static org.assertj.core.api.Assertions.assertThat;

public class AppTest extends ApplicationTest {

    /**
     * Starts the application for testing.
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        new App().start(primaryStage);
    }

    /**
     * Tests if the login screen is loaded by checking the presence of specific UI
     * elements.
     */
    @Test
    public void testLoginScreenLoaded() {
        assertThat(lookup("#saveNoteButton").tryQuery()).isPresent();
        assertThat(lookup("#noteArea").tryQuery()).isPresent();
        assertThat(lookup("#allNotesButton").tryQuery()).isPresent();
        assertThat(lookup("#savedNoteLabel").tryQuery()).isPresent();
        assertThat(lookup("#titleField").tryQuery()).isPresent();
    }
}
