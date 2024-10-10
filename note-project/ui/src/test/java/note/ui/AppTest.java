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
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest extends ApplicationTest {

    private TextField titleArea;
    private TextArea noteArea;
    private Label savedNoteLabel;
    private ListView<String> noteListView;

    @Override
    public void start(Stage primaryStage) throws Exception {
        new App().start(primaryStage);
    }


    @Test
    public void testLoginScreenLoaded() {
        assertThat(lookup("#saveNote").tryQuery()).isPresent();
        assertThat(lookup("#noteArea").tryQuery()).isPresent();
        assertThat(lookup("#allNotes").tryQuery()).isPresent();
        assertThat(lookup("#savedNoteLabel").tryQuery()).isPresent();
        assertThat(lookup("#titleArea").tryQuery()).isPresent();
    }

    


}
