package nl.inholland.quizzapplication.models;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class QuizPage {
    private int timeLimit;

    @JsonProperty("elements")
    private List<QuestionElements> elementsList;

    public QuizPage(){}
    public QuizPage(int timeLimit, List<QuestionElements> elementsList) {
        this.timeLimit = timeLimit;
        this.elementsList = elementsList;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public void setTimeLimit(int timeLimit) {
        this.timeLimit = timeLimit;
    }

    public List<QuestionElements> getElementsList() {
        return elementsList;
    }

    public void setElementsList(List<QuestionElements> elementsList) {
        this.elementsList = elementsList;
    }
}