package nl.inholland.quizzapplication.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import nl.inholland.quizzapplication.utils.SceneManager;

public class ResultsController {

    @FXML private Label playerNameLabel;
    @FXML private Label finalScoreLabel;

    public void setScore(int score) {
        finalScoreLabel.setText("Your final score: " + score);
        String name = GameManager.getInstance().getPlayerName();
        playerNameLabel.setText("Well done, " + (name == null || name.isBlank() ? "Player" : name) + "!");
    }

    @FXML
    private void onBackToMenu() {
        Stage stage = (Stage) finalScoreLabel.getScene().getWindow();
        SceneManager.loadMenuScene(stage);
    }
}
