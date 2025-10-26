package nl.inholland.quizzapplication.models;

import java.util.List;

public class Quiz {
    private String quizId;
    private String title;
    private String description;
    private List<QuizPage> pages;

    // getters & setters
    public String getQuizId() { return quizId; }
    public void setQuizId(String quizId) { this.quizId = quizId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<QuizPage> getPages() { return pages; }
    public void setPages(List<QuizPage> pages) { this.pages = pages; }
}
