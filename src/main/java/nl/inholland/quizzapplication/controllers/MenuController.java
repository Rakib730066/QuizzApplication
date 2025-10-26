package nl.inholland.quizzapplication.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import nl.inholland.quizzapplication.utils.SceneManager;
import java.io.File;

public class MenuController {

    @FXML
    private Button btnLoadQuiz, btnStartQuiz, btnExit;

    private File selectedQuizFile;

    @FXML
    private void initialize() {
        btnLoadQuiz.setOnAction(e -> loadQuiz());
        btnStartQuiz.setOnAction(e -> startQuiz());
        btnExit.setOnAction(e -> System.exit(0));
    }

    private void loadQuiz() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Quiz JSON File");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("JSON Files", "*.json"));
        selectedQuizFile = fileChooser.showOpenDialog(null);

        if (selectedQuizFile != null) {
            btnStartQuiz.setDisable(false);
            new Alert(Alert.AlertType.INFORMATION, "Quiz loaded successfully!").show();
        }
    }

    private void startQuiz() {
        if (selectedQuizFile != null) {
            Stage stage = (Stage) btnStartQuiz.getScene().getWindow();
            SceneManager.loadQuizScene(stage, selectedQuizFile);
        }
    }
}
