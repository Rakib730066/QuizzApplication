package nl.inholland.quizzapplication.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import nl.inholland.quizzapplication.controllers.ResultsController;

import java.io.File;
import java.io.IOException;

public class SceneManager {

    public static void loadMenuScene(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/menu-page.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadQuizScene(Stage stage, File quizFile) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/quiz-page.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadResultsScene(Stage stage, int score) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/results-page.fxml"));
            Scene scene = new Scene(loader.load());
            ResultsController controller = loader.getController();
            controller.setScore(score);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
