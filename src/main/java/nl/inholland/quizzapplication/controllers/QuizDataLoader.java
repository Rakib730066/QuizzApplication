package nl.inholland.quizzapplication.controllers;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import nl.inholland.quizzapplication.models.Quiz;

import java.io.File;
import java.io.IOException;

public class QuizDataLoader {

    public static Quiz loadQuiz(File file) throws IOException {
        if (file == null || !file.exists() || file.length() == 0)
            throw new IOException("Quiz file not found or empty: " + file);

        ObjectMapper mapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        return mapper.readValue(file, Quiz.class);
    }
}
