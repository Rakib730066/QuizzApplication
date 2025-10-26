package nl.inholland.quizzapplication.models;

public class GameResult {
    private String quizId;
    private String name;
    private String results;

    public GameResult() {}
    public GameResult(String quizId, String name, String results) {
        this.quizId = quizId;
        this.name = name;
        this.results = results;
    }
    public String getQuizId() {
        return quizId;
    }
    public void setQuizId(String quizId) { this.quizId = quizId; }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getResults() {
        return results;
    }
    public void setResults(String results) {
        this.results = results;
    }
}
