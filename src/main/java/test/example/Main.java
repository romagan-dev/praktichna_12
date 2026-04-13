package test.example;

import atlantafx.base.theme.PrimerDark;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import test.example.db.DatabaseManager;
import test.example.util.DataGenerator;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Application.setUserAgentStylesheet(new PrimerDark().getUserAgentStylesheet());

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main.fxml"));
        Scene scene = new Scene(loader.load(), 1100, 700);
        stage.setTitle("Student CRUD");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) throws Exception {
        DatabaseManager.createTable();
        DataGenerator.generateIfEmpty();
        launch(args);
    }
}