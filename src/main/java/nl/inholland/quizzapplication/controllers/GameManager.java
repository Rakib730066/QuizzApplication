package nl.inholland.quizzapplication.controllers;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public final class GameManager {
    private static final GameManager INSTANCE = new GameManager();

    private final StringProperty playerName = new SimpleStringProperty("");
    private final IntegerProperty score = new SimpleIntegerProperty(0);
    private final IntegerProperty currentQuestion = new SimpleIntegerProperty(0);

    private GameManager() { }

    public static GameManager getInstance() { return INSTANCE; }

    public String getPlayerName() { return playerName.get(); }
    public void setPlayerName(String name) { playerName.set(name); }
    public StringProperty playerNameProperty() { return playerName; }

    public int getScore() { return score.get(); }
    public void incrementScore() { score.set(score.get() + 1); }
    public IntegerProperty scoreProperty() { return score; }

    public int getCurrentQuestion() { return currentQuestion.get(); }
    public void nextQuestion() { currentQuestion.set(currentQuestion.get() + 1); }
    public IntegerProperty currentQuestionProperty() { return currentQuestion; }

    public void reset() {
        score.set(0);
        currentQuestion.set(0);
        playerName.set("");
    }
}
