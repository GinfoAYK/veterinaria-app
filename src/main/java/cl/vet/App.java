package cl.vet;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class App extends Application {
    @Override
    public void start(Stage stage) throws java.io.IOException {
        stage.setScene(new Scene(new FXMLLoader(App.class.getResource("main.fxml")).load()));
        stage.setTitle("Veterinaria");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
