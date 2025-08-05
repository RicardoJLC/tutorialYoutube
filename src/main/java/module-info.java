module mx.edu.utez.tutorialyoutube {
    requires javafx.controls;
    requires javafx.fxml;


    opens mx.edu.utez.tutorialyoutube to javafx.fxml;
    exports mx.edu.utez.tutorialyoutube;
}