module nl.inholland.quizzapplication {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;

    // Reflection access
    opens nl.inholland.quizzapplication to javafx.fxml;
    opens nl.inholland.quizzapplication.controllers to javafx.fxml, com.fasterxml.jackson.databind;
    opens nl.inholland.quizzapplication.models to com.fasterxml.jackson.databind;
    opens nl.inholland.quizzapplication.utils to javafx.fxml;

    // Exported packages
    exports nl.inholland.quizzapplication;
    exports nl.inholland.quizzapplication.controllers;
}
