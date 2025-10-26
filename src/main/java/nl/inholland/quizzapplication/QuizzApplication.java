package nl.inholland.quizzapplication;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class QuizzApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // ✅ Correct: use getResource() with leading "/" so it works in modular builds
        URL fxmlPath = getClass().getResource("/nl/inholland/quizzapplication/menu-page.fxml");

        if (fxmlPath == null) {
            throw new IllegalStateException("❌ menu-page.fxml not found inside resources/nl/inholland/quizzapplication/");
        }

        FXMLLoader loader = new FXMLLoader(fxmlPath);
        Scene scene = new Scene(loader.load());

        stage.setTitle("Quiz Game!");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
