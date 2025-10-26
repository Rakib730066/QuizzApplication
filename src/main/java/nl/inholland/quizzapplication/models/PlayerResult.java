package nl.inholland.quizzapplication.models;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PlayerResult {
    private List<GameResult> gameResults =  new ArrayList<GameResult>();
    private String playerName;
    private int totalQuestions;
    private int correctQuestions;
    private LocalDate  date;

    public PlayerResult(){}
    public PlayerResult(String playerName, int totalQuestions, int correctQuestions, LocalDate date, List<GameResult> gameResults) {
        this.playerName = playerName;
        this.totalQuestions = totalQuestions;
        this.correctQuestions = correctQuestions;
        this.date = date;
        this.gameResults = gameResults;
    }
    public List<GameResult> getGameResults() {
        return gameResults;
    }
    public void setGameResults(List<GameResult> gameResults) {
        this.gameResults = gameResults;
    }

    public String getPlayerName() {
        return playerName;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }
    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public int getCorrectQuestions() {
        return correctQuestions;
    }
    public void setCorrectQuestions(int correctQuestions) {
        this.correctQuestions = correctQuestions;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}