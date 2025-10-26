package nl.inholland.quizzapplication.models;

public class BooleanElements extends QuestionElements {
    private String labelTrue;
    private String labelFalse;
    private String correctAnswer;

    public String getLabelTrue() { return labelTrue; }
    public void setLabelTrue(String labelTrue) { this.labelTrue = labelTrue; }

    public String getLabelFalse() { return labelFalse; }
    public void setLabelFalse(String labelFalse) { this.labelFalse = labelFalse; }

    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(Object correctAnswer) {
        // handle boolean true/false in JSON
        this.correctAnswer = String.valueOf(correctAnswer);
    }
}
