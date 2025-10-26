package nl.inholland.quizzapplication.models;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonProperty;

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

    @JsonProperty("title")  // ✅ tell Jackson to map JSON "title" → this field
    private String question;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
