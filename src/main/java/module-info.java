module nl.inholland.quizzapplication {
    requires javafx.controls;
    requires javafx.fxml;

    opens nl.inholland.quizzapplication.controllers to javafx.fxml;
    opens nl.inholland.quizzapplication to javafx.graphics;
    exports nl.inholland.quizzapplication;
}
