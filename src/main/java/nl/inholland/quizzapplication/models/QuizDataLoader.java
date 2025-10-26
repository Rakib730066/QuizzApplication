package nl.inholland.quizzapplication.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import nl.inholland.quizzapplication.models.Quiz;

import java.io.File;
import java.io.IOException;

public class QuizDataLoader {
    public static Quiz loadQuiz(File file) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        // Prevent crash on unknown fields
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        return mapper.readValue(file, Quiz.class);
    }
}
