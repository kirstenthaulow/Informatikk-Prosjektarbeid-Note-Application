package note.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The App class extends the JavaFX Application class and serves as the entry
 * point for theapplication.
 * It loads the main view from an FXML file and sets up the primary stage.
 */
public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/mainView.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("Notes App");
        primaryStage.setScene(new Scene(root, 465, 399)); // Juster størrelsen for å matche FXML
        primaryStage.setHeight(476.0);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
