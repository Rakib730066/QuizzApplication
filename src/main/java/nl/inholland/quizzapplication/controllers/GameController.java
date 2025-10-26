package nl.inholland.quizzapplication.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import nl.inholland.quizzapplication.models.BooleanElements;
import nl.inholland.quizzapplication.models.QuestionElements;
import nl.inholland.quizzapplication.models.Quiz;
import nl.inholland.quizzapplication.models.QuizPage;
import nl.inholland.quizzapplication.models.RadioGroupElements;
import nl.inholland.quizzapplication.utils.SceneManager;

import java.io.File;
import java.io.IOException;
import java.time.OffsetDateTime;

public class GameController {

    @FXML private Label questionLabel;
    @FXML private Label timerLabel;
    @FXML private Label messageLabel;
    @FXML private Label scoreLabel;
    @FXML private RadioButton option1;
    @FXML private RadioButton option2;
    @FXML private RadioButton option3;
    @FXML private RadioButton option4;
    @FXML private Button nextButton;
    @FXML private Button finishButton;

    private ToggleGroup answersGroup;
    private Quiz quiz;
    private int currentPage = 0;
    private Timeline timer;
    private final IntegerProperty timeLeft = new SimpleIntegerProperty();

    @FXML
    private void initialize() {
        answersGroup = new ToggleGroup();
        option1.setToggleGroup(answersGroup);
        option2.setToggleGroup(answersGroup);
        option3.setToggleGroup(answersGroup);
        option4.setToggleGroup(answersGroup);

        scoreLabel.textProperty().bind(GameManager.getInstance()
                .scoreProperty()
                .asString("Score: %d"));
    }

    public void setQuiz(Quiz quiz) {
        this.quiz = quiz;
        currentPage = 0;
        GameManager.getInstance().reset(); // reset score for new session
        loadQuestion(currentPage);
    }

    // ===============================
    // Load each question
    // ===============================
    private void loadQuestion(int index) {
        messageLabel.setText("");
        answersGroup.selectToggle(null);

        QuizPage page = quiz.getPages().get(index);
        QuestionElements question = page.getElementsList().get(0);
        questionLabel.setText(question.getQuestion());

        RadioButton[] options = {option1, option2, option3, option4};
        for (RadioButton rb : options) {
            rb.setVisible(false);
            rb.setText("");
        }

        if (question instanceof RadioGroupElements radioQ) {
            var choices = radioQ.getChoices();
            for (int i = 0; i < choices.size() && i < options.length; i++) {
                options[i].setText(choices.get(i));
                options[i].setVisible(true);
            }
        } else if (question instanceof BooleanElements boolQ) {
            option1.setText(boolQ.getLabelTrue());
            option2.setText(boolQ.getLabelFalse());
            option1.setVisible(true);
            option2.setVisible(true);
        }

        boolean isLast = index == quiz.getPages().size() - 1;
        finishButton.setVisible(isLast);
        finishButton.setDisable(!isLast);
        nextButton.setVisible(!isLast);
        nextButton.setDisable(isLast);

        startTimer(page.getTimeLimit());
    }

    // ===============================
    // Next Question
    // ===============================
    @FXML
    private void onNextQuestion() {
        if (!validateSelection()) return;
        checkAnswer();

        if (timer != null) timer.stop();
        if (currentPage < quiz.getPages().size() - 1) {
            currentPage++;
            loadQuestion(currentPage);
        } else {
            onFinishQuiz();
        }
    }

    // ===============================
    // Timer
    // ===============================
    private void startTimer(int seconds) {
        if (timer != null) timer.stop();
        timeLeft.set(seconds);
        timerLabel.textProperty().bind(timeLeft.asString("Time Left: %d s"));

        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeLeft.set(timeLeft.get() - 1);
            if (timeLeft.get() <= 0) {
                timer.stop();
                onTimeUp();
            }
        }));
        timer.setCycleCount(seconds);
        timer.playFromStart();
    }

    private void onTimeUp() {
        if (timer != null) timer.stop();
        messageLabel.setText("⏰ Time’s up!");

        if (currentPage < quiz.getPages().size() - 1) {
            currentPage++;
            GameManager.getInstance().nextQuestion();
            loadQuestion(currentPage);
        } else {
            onFinishQuiz();
        }
    }

    // ===============================
    // Finish Quiz
    // ===============================
    @FXML
    private void onFinishQuiz() {
        if (!validateSelection()) return;
        checkAnswer();
        if (timer != null) timer.stop();

        String player = GameManager.getInstance().getPlayerName();
        int score = GameManager.getInstance().getScore();
        int total = quiz.getPages().size();

        saveResultToJson(player, score, total);

        Stage stage = (Stage) finishButton.getScene().getWindow();
        SceneManager.loadResultsScene(stage, score);
    }

    // ===============================
    // Helpers
    // ===============================
    private boolean validateSelection() {
        RadioButton selectedOption = (RadioButton) answersGroup.getSelectedToggle();
        if (selectedOption == null) {
            messageLabel.setText("Please select an answer before continuing!");
            return false;
        }
        messageLabel.setText("");
        return true;
    }

    private void checkAnswer() {
        RadioButton selectedOption = (RadioButton) answersGroup.getSelectedToggle();
        if (selectedOption == null) return;

        String answer = selectedOption.getText();
        QuestionElements question = quiz.getPages().get(currentPage).getElementsList().get(0);

        if (question instanceof RadioGroupElements radioQ) {
            if (answer.equalsIgnoreCase(radioQ.getCorrectAnswer()))
                GameManager.getInstance().incrementScore();
        } else if (question instanceof BooleanElements boolQ) {
            if (answer.equalsIgnoreCase(boolQ.getCorrectAnswer()))
                GameManager.getInstance().incrementScore();
        }
    }

    private void saveResultToJson(String playerName, int score, int total) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File folder = new File("results");
            if (!folder.exists() && !folder.mkdirs()) {
                showAlert("Warning", "Could not create results folder. Results will not be saved.");
                return;
            }

            String quizId = (quiz.getQuizId() != null && !quiz.getQuizId().isBlank())
                    ? quiz.getQuizId()
                    : "quiz_" + System.currentTimeMillis();

            File file = new File(folder, quizId + "-results.json");

            ObjectNode root;
            ArrayNode resultsArray;

            if (file.exists() && file.length() > 0) {
                root = (ObjectNode) mapper.readTree(file);
                resultsArray = (ArrayNode) root.get("results");
                if (resultsArray == null) resultsArray = mapper.createArrayNode();
            } else {
                root = mapper.createObjectNode();
                resultsArray = mapper.createArrayNode();
                root.put("quizId", quizId);
                root.put("name", quiz.getTitle() != null ? quiz.getTitle() : "Untitled Quiz");
            }

            ObjectNode newResult = mapper.createObjectNode();
            newResult.put("playerName", playerName != null ? playerName : "Unknown Player");
            newResult.put("totalQuestions", total);
            newResult.put("correctQuestions", score);
            newResult.put("date", OffsetDateTime.now().toString());

            resultsArray.add(newResult);
            root.set("results", resultsArray);
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, root);

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to save quiz results.");
        }
    }

    private void showAlert(String title, String message) {
        javafx.application.Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
}
