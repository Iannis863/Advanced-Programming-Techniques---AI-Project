package mlframework.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("Main.fxml")));
        primaryStage.setTitle("ML Framework Bonus Activity");
        primaryStage.setScene(new Scene(root, 500, 500));
        primaryStage.show();
    }

    static void main(String[] args) {
        launch(args);
    }
}