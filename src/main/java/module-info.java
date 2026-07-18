module com.javafx.javafxproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.javafx.javafxproject to javafx.fxml;
    exports com.javafx.javafxproject;
}