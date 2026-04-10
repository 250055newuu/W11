module com.example.w11l2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.w11l2 to javafx.fxml;
    exports com.example.w11l2;
}