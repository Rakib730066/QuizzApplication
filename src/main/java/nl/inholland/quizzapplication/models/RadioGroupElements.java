package nl.inholland.quizzapplication.models;

import java.util.List;

public class RadioGroupElements extends QuestionElements {
    private List<String> choices;
    private String correctAnswer;

    public List<String> getChoices() { return choices; }
    public void setChoices(List<String> choices) { this.choices = choices; }

    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }
}
