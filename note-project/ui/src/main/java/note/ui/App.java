    package note.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/note/ui/mainView.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("Notatapp");
        primaryStage.setScene(new Scene(root, 465, 399)); // Juster størrelsen for å matche FXML
        primaryStage.setHeight(476.0);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
