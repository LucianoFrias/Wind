module org.wind.wind {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.wind.wind to javafx.fxml;
    exports org.wind.wind;
    exports org.wind.wind.controllers;
    opens org.wind.wind.controllers to javafx.fxml;
    opens org.wind.wind.models to javafx.base;
}