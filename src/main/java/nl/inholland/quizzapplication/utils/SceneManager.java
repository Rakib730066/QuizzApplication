package nl.inholland.quizzapplication.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import nl.inholland.quizzapplication.controllers.GameController;
import nl.inholland.quizzapplication.controllers.ResultsController;
import nl.inholland.quizzapplication.models.Quiz;

import java.io.IOException;
import java.net.URL;

public class SceneManager {

    private static FXMLLoader loaderFrom(String resource) {
        URL url = SceneManager.class.getResource(resource);
        if (url == null) {
            throw new IllegalStateException("❌ FXML not found: " + resource);
        }
        return new FXMLLoader(url);
    }

    public static void loadMenuScene(Stage stage) {
        try {
            FXMLLoader loader = loaderFrom("/nl/inholland/quizzapplication/menu-page.fxml");
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadQuizScene(Stage stage, Quiz quiz) {
        try {
            FXMLLoader loader = loaderFrom("/nl/inholland/quizzapplication/quiz-page.fxml");
            Scene scene = new Scene(loader.load());

            // ✅ Correct: this FXML uses GameController
            GameController controller = loader.getController();
            controller.setQuiz(quiz);

            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadResultsScene(Stage stage, int score) {
        try {
            FXMLLoader loader = loaderFrom("/nl/inholland/quizzapplication/results-page.fxml");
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
