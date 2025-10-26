package nl.inholland.quizzapplication.models;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = RadioGroupElements.class, name = "radiogroup"),
        @JsonSubTypes.Type(value = BooleanElements.class, name = "boolean")
})
public abstract class QuestionElements {
    private String name;
    private String title;

    public String getQuestion() { return title; } // used in controller
    public void setQuestion(String title) { this.title = title; }
}
