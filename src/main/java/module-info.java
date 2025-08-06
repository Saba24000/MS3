module com.example.tt {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.tt to javafx.fxml;
    exports com.example.tt;
}