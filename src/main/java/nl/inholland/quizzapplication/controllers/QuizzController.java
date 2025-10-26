package nl.inholland.quizzapplication.controllers;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import javafx.stage.Stage;
import nl.inholland.quizzapplication.utils.SceneManager;

public class QuizzController {

    @FXML
    private Label lblQuestion, lblTimer, lblScore;

    @FXML
    private VBox vboxChoices;

    @FXML
    private Button btnNext;

    private int currentQuestion = 0;
    private int score = 0;
    private Timeline timer;

    @FXML
    private void initialize() {
        lblQuestion.setText("Sample question...");
        lblScore.setText("0");
        lblTimer.setText("30");
        btnNext.setOnAction(e -> nextQuestion());
        startTimer();
    }

    private void startTimer() {
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            int time = Integer.parseInt(lblTimer.getText());
            if (time > 0) {
                lblTimer.setText(String.valueOf(time - 1));
            } else {
                timer.stop();
                nextQuestion();
            }
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
    }

    private void nextQuestion() {
        Stage stage = (Stage) btnNext.getScene().getWindow();
        SceneManager.loadResultsScene(stage, score);
    }
}
