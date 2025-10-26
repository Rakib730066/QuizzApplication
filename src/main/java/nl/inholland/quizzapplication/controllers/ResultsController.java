package nl.inholland.quizzapplication.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import nl.inholland.quizzapplication.utils.SceneManager;

public class ResultsController {

    @FXML
    private Label lblFinalScore;

    @FXML
    private Button btnBackToMenu;

    @FXML
    private void initialize() {
        btnBackToMenu.setOnAction(e -> {
            Stage stage = (Stage) btnBackToMenu.getScene().getWindow();
            SceneManager.loadMenuScene(stage);
        });
    }

    public void setScore(int score) {
        lblFinalScore.setText("Your score: " + score);
    }
}
