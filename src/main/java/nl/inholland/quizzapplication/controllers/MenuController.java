package nl.inholland.quizzapplication.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import nl.inholland.quizzapplication.models.Quiz;
import nl.inholland.quizzapplication.utils.SceneManager;

import java.io.File;
import java.io.IOException;

public class MenuController {

    @FXML private Button btnLoadQuiz;
    @FXML private Button btnStartQuiz;
    @FXML private Button btnExit;
    @FXML private TextField playerNameField;
    @FXML private Label fileStatusLabel;

    private Quiz loadedQuiz;

    @FXML
    private void initialize() {
        btnStartQuiz.setDisable(true);
    }

    @FXML
    private void loadQuiz() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Quiz JSON File");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("JSON Files", "*.json"));

        File file = chooser.showOpenDialog(btnLoadQuiz.getScene().getWindow());
        if (file == null) return;

        try {
            loadedQuiz = QuizDataLoader.loadQuiz(file);
            fileStatusLabel.setText("Quiz loaded: " + file.getName());
            btnStartQuiz.setDisable(false);
        } catch (IOException ex) {
            ex.printStackTrace();
            showError("Failed to load quiz file!");
        }
    }

    @FXML
    private void startQuiz() {
        if (loadedQuiz == null) {
            showWarn("Please load a quiz first!");
            return;
        }

        String name = playerNameField.getText() == null ? "" : playerNameField.getText().trim();
        GameManager.getInstance().setPlayerName(name);

        Stage stage = (Stage) btnStartQuiz.getScene().getWindow();
        SceneManager.loadQuizScene(stage, loadedQuiz);
    }

    @FXML
    private void exitApplication() {
        System.exit(0);
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg);
        a.setHeaderText("Error");
        a.showAndWait();
    }

    private void showWarn(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING, msg);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
