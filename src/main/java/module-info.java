module com.example.campusportalui {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.campusportalui to javafx.fxml;
    exports com.example.campusportalui;
}