module org.wind.wind {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.wind.wind to javafx.fxml;
    exports org.wind.wind;
}