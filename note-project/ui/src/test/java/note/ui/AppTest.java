package note.ui;

import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import static org.assertj.core.api.Assertions.assertThat;

public class AppTest extends ApplicationTest {


    @Override
    public void start(Stage primaryStage) throws Exception {
        new App().start(primaryStage);
    }


    @Test
    public void testLoginScreenLoaded() {
        assertThat(lookup("#saveNoteButton").tryQuery()).isPresent();
        assertThat(lookup("#noteArea").tryQuery()).isPresent();
        assertThat(lookup("#allNotesButton").tryQuery()).isPresent();
        assertThat(lookup("#savedNoteLabel").tryQuery()).isPresent();
        assertThat(lookup("#titleField").tryQuery()).isPresent();
    }

    


}
